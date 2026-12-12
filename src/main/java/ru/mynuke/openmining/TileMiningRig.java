package ru.mynuke.openmining;

import com.mojang.authlib.GameProfile;
import li.cil.oc.api.Network;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Context;
import li.cil.oc.api.network.Connector;
import li.cil.oc.api.network.Visibility;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.SoundCategory;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.ItemStackHandler;

import javax.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

public class TileMiningRig extends TileOCBase {
    public static final int SLOTS = 8;

    private boolean dirtyStats = true;
    private int cardCount;
    private double ratePerTick;   // мини-единиц MyCoin в тик
    private double powerPerTick;  // энергия OC в тик
    private int noise;

    private boolean running;
    private UUID minerId;
    private String minerName;
    private double accumulator;
    private boolean powered;
    private int tickCounter;

    public final ItemStackHandler cards = new ItemStackHandler(SLOTS) {
        @Override
        public net.minecraft.item.ItemStack insertItem(int slot, net.minecraft.item.ItemStack stack, boolean simulate) {
            if (GpuInfo.tierOf(stack) == 0) return stack;
            return super.insertItem(slot, stack, simulate);
        }

        @Override
        public int getSlotLimit(int slot) {
            return 1;
        }

        @Override
        protected void onContentsChanged(int slot) {
            dirtyStats = true;
            markDirty();
        }
    };

    public TileMiningRig() {
        node = Network.newNode(this, Visibility.Network)
                .withComponent("mining_rig")
                .withConnector(ModConfig.rigBufferSize)
                .create();
    }

    // ---------------------------------------------------------------- логика

    private void recalc() {
        dirtyStats = false;
        cardCount = 0;
        ratePerTick = 0;
        powerPerTick = 0;
        noise = 0;
        for (int i = 0; i < SLOTS; i++) {
            ItemStack s = cards.getStackInSlot(i);
            int tier = GpuInfo.tierOf(s);
            if (tier > 0) {
                int idx = tier - 1;
                cardCount++;
                ratePerTick += ModConfig.gpuCoinsPerMinute[idx] * CoinData.UNIT / 1200.0;
                powerPerTick += ModConfig.gpuPower[idx];
                noise += ModConfig.gpuNoise[idx];
            }
        }
    }

    private void ensureStats() {
        if (dirtyStats) recalc();
    }

    @Override
    protected void serverTick() {
        ensureStats();
        if (!running || cardCount == 0 || node == null || node.network() == null) {
            powered = false;
            return;
        }
        powered = ((Connector) node).tryChangeBuffer(-powerPerTick);
        if (powered) accumulator += ratePerTick;
        tickCounter++;
        if (tickCounter % 20 == 0) flush();
        if (powered && ModConfig.noiseEnabled && tickCounter % 40 == 0) {
            float vol = (float) Math.min(3.0, noise * ModConfig.noiseVolumePerPoint);
            if (vol > 0.01f) {
                world.playSound(null, pos, SoundEvents.ITEM_ELYTRA_FLYING, SoundCategory.BLOCKS, vol, 1.6f);
            }
        }
    }

    /** Переводит накопленную добычу на счёт майнера. */
    private void flush() {
        if (minerId == null) return;
        long units = (long) Math.floor(accumulator);
        if (units <= 0) return;
        CoinData d = CoinData.get();
        if (d == null) return;
        d.add(minerId, minerName, units);
        accumulator -= units;
        markDirty();
    }

    /** Вызывается блоком при разрушении. */
    public void onBroken() {
        flush();
        for (int i = 0; i < SLOTS; i++) {
            ItemStack s = cards.getStackInSlot(i);
            if (!s.isEmpty()) InventoryHelper.spawnItemStack(world, pos.getX(), pos.getY(), pos.getZ(), s);
        }
    }

    // ---------------------------------------------------------------- API OpenComputers

    @Callback(doc = "function(nick:string):boolean -- Запустить майнинг на счёт указанного игрока.")
    public Object[] mining_start(Context context, Arguments args) {
        String nick = args.checkString(0);
        ensureStats();
        if (cardCount == 0) return new Object[]{null, Msg.t("no_cards")};
        GameProfile p = CoinData.resolve(nick);
        if (p == null) return new Object[]{null, Msg.t("player_not_found", nick)};
        if (running) flush();
        minerId = p.getId();
        minerName = p.getName();
        running = true;
        tickCounter = 0;
        CoinData d = CoinData.get();
        if (d != null) d.remember(minerId, minerName);
        markDirty();
        return new Object[]{true};
    }

    @Callback(doc = "function():boolean -- Остановить майнинг. Возвращает true, если майнинг был запущен.")
    public Object[] mining_stop(Context context, Arguments args) {
        boolean was = running;
        if (was) flush();
        running = false;
        powered = false;
        markDirty();
        return new Object[]{was};
    }

    @Callback(doc = "function():table -- Статус: running, player, powered, cardCount, powerPerTick, noise, coinsPerMinute, cards{slot,name,source,tier,coinsPerMinute,powerPerTick,noise}.")
    public Object[] mining_status(Context context, Arguments args) {
        ensureStats();
        Map<String, Object> st = new LinkedHashMap<>();
        st.put("running", running);
        if (running && minerName != null) st.put("player", minerName);
        st.put("powered", running && powered);
        st.put("cardCount", cardCount);
        st.put("powerPerTick", powerPerTick);
        st.put("noise", noise);
        st.put("coinsPerMinute", ratePerTick * 1200.0 / CoinData.UNIT);
        Map<Object, Object> list = new LinkedHashMap<>();
        int n = 0;
        for (int i = 0; i < SLOTS; i++) {
            ItemStack s = cards.getStackInSlot(i);
            int tier = GpuInfo.tierOf(s);
            if (tier == 0) continue;
            Map<String, Object> c = new LinkedHashMap<>();
            c.put("slot", i + 1);
            c.put("name", s.getDisplayName());
            c.put("source", GpuInfo.isOwn(s) ? "mynuke" : "opencomputers");
            c.put("tier", tier);
            c.put("coinsPerMinute", ModConfig.gpuCoinsPerMinute[tier - 1]);
            c.put("powerPerTick", ModConfig.gpuPower[tier - 1]);
            c.put("noise", ModConfig.gpuNoise[tier - 1]);
            list.put(++n, c);
        }
        st.put("cards", list);
        return new Object[]{st};
    }

    @Callback(doc = "function([nick:string]):number -- Баланс MyCoin игрока. Без аргумента — баланс текущего майнера этого рига.")
    public Object[] mybalance(Context context, Arguments args) {
        return CoinData.balanceCall(args.optString(0, null), minerId);
    }

    // ---------------------------------------------------------------- NBT / capability

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        cards.deserializeNBT(nbt.getCompoundTag("Cards"));
        running = nbt.getBoolean("Running");
        accumulator = nbt.getDouble("Acc");
        minerName = nbt.hasKey("MinerName") ? nbt.getString("MinerName") : null;
        try {
            minerId = nbt.hasKey("MinerId") ? UUID.fromString(nbt.getString("MinerId")) : null;
        } catch (IllegalArgumentException e) {
            minerId = null;
        }
        if (minerId == null) running = false;
        dirtyStats = true;
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        nbt.setTag("Cards", cards.serializeNBT());
        nbt.setBoolean("Running", running);
        nbt.setDouble("Acc", accumulator);
        if (minerId != null) nbt.setString("MinerId", minerId.toString());
        if (minerName != null) nbt.setString("MinerName", minerName);
        return nbt;
    }

    @Override
    public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
    }

    @Nullable
    @Override
    public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(cards);
        }
        return super.getCapability(capability, facing);
    }
}

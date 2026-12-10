package ru.mynuke.openmining;

import li.cil.oc.api.Network;
import li.cil.oc.api.machine.Arguments;
import li.cil.oc.api.machine.Callback;
import li.cil.oc.api.machine.Context;
import li.cil.oc.api.network.Connector;
import li.cil.oc.api.network.Visibility;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.ItemStackHandler;

import javax.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

public class TileAntenna extends TileOCBase {
    public static final int SLOTS = 9;

    private UUID ownerId;
    private String ownerName;
    private boolean online;

    public final ItemStackHandler inv = new ItemStackHandler(SLOTS) {
        @Override
        protected void onContentsChanged(int slot) {
            markDirty();
        }
    };

    /** Внешний доступ (воронки, трубы и т.п.): только извлечение, с любой стороны. */
    private final IItemHandler external = new IItemHandler() {
        @Override
        public int getSlots() {
            return inv.getSlots();
        }

        @Override
        public ItemStack getStackInSlot(int slot) {
            return inv.getStackInSlot(slot);
        }

        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            return stack;
        }

        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            return inv.extractItem(slot, amount, simulate);
        }

        @Override
        public int getSlotLimit(int slot) {
            return inv.getSlotLimit(slot);
        }
    };

    public TileAntenna() {
        node = Network.newNode(this, Visibility.Network)
                .withComponent("mycoin_antenna")
                .withConnector(ModConfig.antennaBufferSize)
                .create();
    }

    public UUID getOwnerId() {
        return ownerId;
    }

    public void setOwner(EntityPlayer player) {
        ownerId = player.getUniqueID();
        ownerName = player.getName();
        CoinData d = CoinData.get();
        if (d != null) d.remember(ownerId, ownerName);
        markDirty();
    }

    @Override
    protected void serverTick() {
        if (node == null || node.network() == null) {
            online = false;
            return;
        }
        online = ModConfig.antennaIdlePower <= 0 || ((Connector) node).tryChangeBuffer(-ModConfig.antennaIdlePower);
    }

    public void onBroken() {
        for (int i = 0; i < SLOTS; i++) {
            ItemStack s = inv.getStackInSlot(i);
            if (!s.isEmpty()) InventoryHelper.spawnItemStack(world, pos.getX(), pos.getY(), pos.getZ(), s);
        }
    }

    // ---------------------------------------------------------------- API OpenComputers

    private static Object[] fail(String msg) {
        return new Object[]{null, msg};
    }

    @Callback(doc = "function():table -- Список товаров: [номер] = {id, name, item, meta, price}.")
    public Object[] kriptoshop_list(Context context, Arguments args) {
        if (!online) return fail("antenna has no power");
        Map<Object, Object> list = new LinkedHashMap<>();
        for (Shop.Entry e : Shop.all()) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", e.id);
            m.put("name", e.displayName());
            m.put("item", e.itemId);
            m.put("meta", e.meta);
            m.put("price", e.price());
            list.put(e.id, m);
        }
        return new Object[]{list};
    }

    @Callback(doc = "function(id:number, count:number):boolean, number -- Купить товар. Оплата с счёта владельца антенны. Возвращает true и потраченную сумму.")
    public Object[] kriptoshop_buy(Context context, Arguments args) {
        int id = args.checkInteger(0);
        int count = args.checkInteger(1);
        if (!online) return fail("antenna has no power");
        if (count < 1 || count > ModConfig.maxBuyAmount) return fail("count must be 1.." + ModConfig.maxBuyAmount);
        Shop.Entry e = Shop.get(id);
        if (e == null) return fail("no such item: " + id);
        if (ownerId == null) return fail("antenna has no owner (right-click it to claim)");
        CoinData d = CoinData.get();
        if (d == null) return fail("server not available");

        long cost = e.priceMilli * count;
        long have = d.getBalance(ownerId);
        if (have < cost) {
            return fail("insufficient funds: need " + CoinData.fmt(cost) + ", have " + CoinData.fmt(have));
        }

        // Проверка места на копии инвентаря
        ItemStackHandler tmp = new ItemStackHandler(SLOTS);
        tmp.deserializeNBT(inv.serializeNBT());
        int left = count;
        while (left > 0) {
            int n = Math.min(left, e.stack.getMaxStackSize());
            ItemStack s = e.stack.copy();
            s.setCount(n);
            if (!ItemHandlerHelper.insertItem(tmp, s, false).isEmpty()) return fail("not enough space in antenna inventory");
            left -= n;
        }

        if (!((Connector) node).tryChangeBuffer(-ModConfig.antennaOrderEnergy)) return fail("not enough energy for the order");

        d.withdraw(ownerId, cost);
        left = count;
        while (left > 0) {
            int n = Math.min(left, e.stack.getMaxStackSize());
            ItemStack s = e.stack.copy();
            s.setCount(n);
            ItemHandlerHelper.insertItem(inv, s, false);
            left -= n;
        }
        return new Object[]{true, cost / (double) CoinData.UNIT};
    }

    @Callback(doc = "function([nick:string]):number -- Баланс MyCoin игрока. Без аргумента — баланс владельца антенны.")
    public Object[] mybalance(Context context, Arguments args) {
        return CoinData.balanceCall(args.optString(0, null), ownerId);
    }

    @Callback(doc = "function():string -- Ник владельца антенны (с его счёта идёт оплата) или nil.")
    public Object[] kriptoshop_owner(Context context, Arguments args) {
        return new Object[]{ownerName};
    }

    // ---------------------------------------------------------------- NBT / capability

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        inv.deserializeNBT(nbt.getCompoundTag("Inv"));
        ownerName = nbt.hasKey("OwnerName") ? nbt.getString("OwnerName") : null;
        try {
            ownerId = nbt.hasKey("OwnerId") ? UUID.fromString(nbt.getString("OwnerId")) : null;
        } catch (IllegalArgumentException e) {
            ownerId = null;
        }
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        nbt.setTag("Inv", inv.serializeNBT());
        if (ownerId != null) nbt.setString("OwnerId", ownerId.toString());
        if (ownerName != null) nbt.setString("OwnerName", ownerName);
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
            return CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(external);
        }
        return super.getCapability(capability, facing);
    }
}

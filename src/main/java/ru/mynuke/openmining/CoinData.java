package ru.mynuke.openmining;

import com.mojang.authlib.GameProfile;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.PlayerProfileCache;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.fml.common.FMLCommonHandler;

import java.util.*;

/** Глобальное хранилище счетов MyCoin (сохраняется в мире, привязка по UUID). 1 MyCoin = 1000 мини-единиц. */
public class CoinData extends WorldSavedData {
    public static final String ID = "mynuke_openmining";
    public static final long UNIT = 1000L;

    private final Map<UUID, Long> balances = new HashMap<>();
    private final Map<UUID, String> names = new HashMap<>();

    public CoinData() {
        super(ID);
    }

    public CoinData(String name) {
        super(name);
    }

    public static CoinData get() {
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null) return null;
        MapStorage storage = server.getWorld(0).getMapStorage();
        CoinData data = (CoinData) storage.getOrLoadData(CoinData.class, ID);
        if (data == null) {
            data = new CoinData();
            storage.setData(ID, data);
        }
        return data;
    }

    public static String fmt(long milli) {
        return String.format(Locale.ROOT, "%.3f", milli / (double) UNIT);
    }

    public long getBalance(UUID id) {
        Long v = balances.get(id);
        return v == null ? 0L : v;
    }

    public void remember(UUID id, String name) {
        if (name != null && !name.equals(names.get(id))) {
            names.put(id, name);
            markDirty();
        }
    }

    public void add(UUID id, String name, long delta) {
        long cur = getBalance(id);
        long n = cur + delta;
        if (delta > 0 && n < cur) n = Long.MAX_VALUE;
        if (n < 0) n = 0;
        balances.put(id, n);
        if (name != null) names.put(id, name);
        markDirty();
    }

    public void set(UUID id, String name, long value) {
        balances.put(id, Math.max(0, value));
        if (name != null) names.put(id, name);
        markDirty();
    }

    public boolean withdraw(UUID id, long amount) {
        long cur = getBalance(id);
        if (cur < amount) return false;
        balances.put(id, cur - amount);
        markDirty();
        return true;
    }

    /** Поиск игрока по нику: онлайн -> известные счета -> кэш профилей сервера (без обращения к сети). */
    public static GameProfile resolve(String nick) {
        MinecraftServer s = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (s == null || nick == null) return null;
        EntityPlayerMP online = s.getPlayerList().getPlayerByUsername(nick);
        if (online != null) return online.getGameProfile();
        CoinData d = get();
        if (d != null) {
            for (Map.Entry<UUID, String> e : d.names.entrySet()) {
                if (e.getValue().equalsIgnoreCase(nick)) return new GameProfile(e.getKey(), e.getValue());
            }
        }
        PlayerProfileCache cache = s.getPlayerProfileCache();
        for (String n : cache.getUsernames()) {
            if (n.equalsIgnoreCase(nick)) return cache.getGameProfileForUsername(n);
        }
        return null;
    }

    /** Общая реализация API mybalance([ник]) для рига и антенны. */
    public static Object[] balanceCall(String nick, UUID defId) {
        CoinData d = get();
        if (d == null) return new Object[]{null, Msg.t("server_unavailable")};
        UUID id;
        if (nick == null || nick.isEmpty()) {
            if (defId == null) return new Object[]{null, Msg.t("nick_required")};
            id = defId;
        } else {
            GameProfile p = resolve(nick);
            if (p == null) return new Object[]{null, Msg.t("player_not_found", nick)};
            id = p.getId();
            d.remember(id, p.getName());
        }
        return new Object[]{d.getBalance(id) / (double) UNIT};
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        balances.clear();
        names.clear();
        NBTTagList list = nbt.getTagList("accounts", Constants.NBT.TAG_COMPOUND);
        for (int i = 0; i < list.tagCount(); i++) {
            NBTTagCompound t = list.getCompoundTagAt(i);
            try {
                UUID id = UUID.fromString(t.getString("id"));
                balances.put(id, t.getLong("balance"));
                if (t.hasKey("name")) names.put(id, t.getString("name"));
            } catch (IllegalArgumentException ignored) {
            }
        }
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        Set<UUID> ids = new HashSet<>(balances.keySet());
        ids.addAll(names.keySet());
        NBTTagList list = new NBTTagList();
        for (UUID id : ids) {
            NBTTagCompound t = new NBTTagCompound();
            t.setString("id", id.toString());
            t.setLong("balance", getBalance(id));
            String n = names.get(id);
            if (n != null) t.setString("name", n);
            list.appendTag(t);
        }
        nbt.setTag("accounts", list);
        return nbt;
    }
}

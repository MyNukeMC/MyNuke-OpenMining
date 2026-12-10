package ru.mynuke.openmining;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;

public class Shop {
    public static class Entry {
        public final int id;
        public final String itemId;
        public final int meta;
        public final ItemStack stack;
        public final String customName;
        public final long priceMilli;

        Entry(int id, String itemId, int meta, ItemStack stack, String customName, long priceMilli) {
            this.id = id;
            this.itemId = itemId;
            this.meta = meta;
            this.stack = stack;
            this.customName = customName;
            this.priceMilli = priceMilli;
        }

        public String displayName() {
            return (customName != null && !customName.isEmpty()) ? customName : stack.getDisplayName();
        }

        public double price() {
            return priceMilli / (double) CoinData.UNIT;
        }
    }

    private static final List<Entry> ENTRIES = new ArrayList<>();

    public static List<Entry> all() {
        return ENTRIES;
    }

    public static Entry get(int id) {
        return (id >= 1 && id <= ENTRIES.size()) ? ENTRIES.get(id - 1) : null;
    }

    public static void load(String[] lines) {
        ENTRIES.clear();
        for (String raw : lines) {
            String line = raw.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            try {
                String name = null;
                int bar = line.indexOf('|');
                if (bar >= 0) {
                    name = line.substring(bar + 1).trim();
                    line = line.substring(0, bar).trim();
                }
                int eq = line.lastIndexOf('=');
                if (eq < 0) throw new IllegalArgumentException("нет '=' с ценой");
                String spec = line.substring(0, eq).trim();
                double price = Double.parseDouble(line.substring(eq + 1).trim());
                int meta = 0;
                int at = spec.lastIndexOf('@');
                if (at >= 0) {
                    meta = Integer.parseInt(spec.substring(at + 1).trim());
                    spec = spec.substring(0, at).trim();
                }
                Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(spec));
                if (item == null || item == Items.AIR) throw new IllegalArgumentException("предмет не найден: " + spec);
                long milli = Math.round(price * CoinData.UNIT);
                if (milli <= 0) throw new IllegalArgumentException("цена должна быть > 0");
                ENTRIES.add(new Entry(ENTRIES.size() + 1, spec, meta, new ItemStack(item, 1, meta), name, milli));
            } catch (Exception ex) {
                MyNukeOpenMining.LOGGER.warn("Магазин: пропущена строка '{}': {}", raw, ex.getMessage());
            }
        }
        MyNukeOpenMining.LOGGER.info("Магазин MyCoin: загружено товаров: {}", ENTRIES.size());
    }
}

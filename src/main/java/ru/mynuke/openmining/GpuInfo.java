package ru.mynuke.openmining;

import li.cil.oc.api.Items;
import li.cil.oc.api.detail.ItemInfo;
import net.minecraft.item.ItemStack;

import java.util.Locale;

/** Определяет, годится ли предмет как видеокарта для рига, и какому уровню (1..5) он соответствует. */
public class GpuInfo {
    public static boolean isOwn(ItemStack s) {
        return s.getItem() instanceof ItemGpu;
    }

    /** Внутреннее имя предмета OpenComputers (например graphicscard1) или null, если это не предмет OC. */
    public static String ocName(ItemStack s) {
        if (s.isEmpty()) return null;
        try {
            ItemInfo info = Items.get(s);
            return info == null ? null : info.name();
        } catch (Throwable t) {
            return null;
        }
    }

    /** 0 — предмет не подходит; 1..5 — уровень карты в риге. */
    public static int tierOf(ItemStack s) {
        if (s.isEmpty()) return 0;
        if (s.getItem() instanceof ItemGpu) return ((ItemGpu) s.getItem()).tier;
        if (!ModConfig.ocGpuEnabled) return 0;
        String n = ocName(s);
        if (n == null) return 0;
        Integer t = ModConfig.ocGpuTiers.get(n.toLowerCase(Locale.ROOT));
        return t == null ? 0 : t;
    }
}

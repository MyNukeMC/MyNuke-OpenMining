package ru.mynuke.openmining;

import net.minecraftforge.common.config.Configuration;

import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class ModConfig {
    public static final int GPU_TIERS = 5;

    public static double[] gpuCoinsPerMinute = {0.5, 1.5, 4.0, 10.0, 25.0};
    public static double[] gpuPower = {1.0, 2.5, 6.0, 14.0, 30.0};
    public static int[] gpuNoise = {1, 2, 4, 7, 10};

    public static boolean noiseEnabled = true;
    public static double noiseVolumePerPoint = 0.05;
    public static double rigBufferSize = 5000.0;

    public static double antennaBufferSize = 1000.0;
    public static double antennaIdlePower = 0.1;
    public static double antennaOrderEnergy = 100.0;

    public static int maxBuyAmount = 576;

    public static final String[] DEFAULT_SHOP = {
            "minecraft:coal=1",
            "minecraft:iron_ingot=3",
            "minecraft:gold_ingot=6",
            "minecraft:redstone=2",
            "minecraft:glowstone_dust=3",
            "minecraft:quartz=3",
            "minecraft:blaze_rod=12",
            "minecraft:obsidian=8",
            "minecraft:ender_pearl=15",
            "minecraft:golden_apple=25",
            "minecraft:emerald=30",
            "minecraft:diamond=40"
    };
    public static String[] shopLines = DEFAULT_SHOP;

    // Видеокарты OpenComputers в майнинг риге: имя предмета OC -> уровень карты в риге (1..5)
    public static final String[] DEFAULT_OC_GPU = {
            "graphicscard1=2", "graphicscard2=3", "graphicscard3=4", "apu1=3", "apu2=4"
    };
    public static boolean ocGpuEnabled = true;
    public static Map<String, Integer> ocGpuTiers = parseTiers(DEFAULT_OC_GPU);

    // Язык сообщений об ошибках API для компьютеров: en, ru, uk, de или fr
    public static String apiLanguage = "en";

    private static Map<String, Integer> parseTiers(String[] lines) {
        Map<String, Integer> m = new HashMap<>();
        for (String l : lines) {
            try {
                int eq = l.lastIndexOf('=');
                String name = l.substring(0, eq).trim().toLowerCase(Locale.ROOT);
                int t = Integer.parseInt(l.substring(eq + 1).trim());
                if (!name.isEmpty() && t >= 1 && t <= GPU_TIERS) m.put(name, t);
            } catch (Exception ignored) {
            }
        }
        return m;
    }

    private static double[] fit(double[] v, double[] def) {
        return (v != null && v.length == def.length) ? v : def;
    }

    private static int[] fit(int[] v, int[] def) {
        return (v != null && v.length == def.length) ? v : def;
    }

    public static void load(File file) {
        Configuration c = new Configuration(file);
        try {
            c.load();
            gpuCoinsPerMinute = fit(c.get("gpu", "coinsPerMinute", gpuCoinsPerMinute,
                    "Доход MyCoin в минуту для видеокарт уровней 1..5 (ровно 5 значений)", 0.0, 1.0e6).getDoubleList(), gpuCoinsPerMinute);
            gpuPower = fit(c.get("gpu", "powerPerTick", gpuPower,
                    "Потребление энергии OpenComputers в тик для уровней 1..5", 0.0, 1.0e6).getDoubleList(), gpuPower);
            gpuNoise = fit(c.get("gpu", "noise", gpuNoise,
                    "Уровень шума карт уровней 1..5 (суммируется по ригу)", 0, 100000).getIntList(), gpuNoise);

            noiseEnabled = c.getBoolean("noiseEnabled", "mining", noiseEnabled,
                    "Риг шумит (звук вентиляторов) во время майнинга");
            noiseVolumePerPoint = c.get("mining", "noiseVolumePerPoint", noiseVolumePerPoint,
                    "Громкость звука на 1 единицу шума (максимум 3.0 ~ слышно за ~48 блоков)", 0.0, 10.0).getDouble();
            rigBufferSize = c.get("mining", "rigBufferSize", rigBufferSize,
                    "Размер энергобуфера майнинг рига (ед. энергии OC)", 1.0, 1.0e7).getDouble();

            antennaBufferSize = c.get("antenna", "bufferSize", antennaBufferSize,
                    "Размер энергобуфера антенны", 1.0, 1.0e7).getDouble();
            antennaIdlePower = c.get("antenna", "idlePowerPerTick", antennaIdlePower,
                    "Постоянное потребление антенны в тик (без энергии антенна не работает)", 0.0, 1.0e6).getDouble();
            antennaOrderEnergy = c.get("antenna", "energyPerOrder", antennaOrderEnergy,
                    "Энергия, списываемая за один заказ (kriptoshop_buy)", 0.0, 1.0e6).getDouble();

            apiLanguage = c.getString("apiLanguage", "general", apiLanguage,
                    "Язык сообщений об ошибках для компьютеров OC: en, ru, uk, de или fr");
            ocGpuEnabled = c.getBoolean("enabled", "compat", ocGpuEnabled,
                    "Разрешить использовать видеокарты и APU из OpenComputers в майнинг риге");
            ocGpuTiers = parseTiers(c.getStringList("ocGraphicsCards", "compat", DEFAULT_OC_GPU,
                    "Соответствие: внутреннее имя предмета OC = уровень карты в риге (1..5).\n"
                            + "Имя предмета в руке показывает команда /mycoin item"));

            maxBuyAmount = c.getInt("maxBuyAmount", "shop", maxBuyAmount, 1, 100000,
                    "Максимум штук за один вызов kriptoshop_buy");
            shopLines = c.getStringList("items", "shop", DEFAULT_SHOP,
                    "Список товаров. Номер товара = порядковый номер строки (с 1).\n"
                            + "Формат: modid:предмет[@meta]=цена_за_1_шт[|Своё название]\n"
                            + "Примеры: minecraft:dye@4=2|Лазурит   opencomputers:material@0=5");
        } finally {
            if (c.hasChanged()) c.save();
        }
    }
}

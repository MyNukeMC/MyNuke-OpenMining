package ru.mynuke.openmining;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

import java.util.Locale;

@Mod.EventBusSubscriber(modid = MyNukeOpenMining.MODID, value = Side.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent e) {
        reg(ModContent.MINING_RIG_ITEM);
        reg(ModContent.ANTENNA_ITEM);
        for (Item g : ModContent.GPU) reg(g);
    }

    private static void reg(Item item) {
        ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
    }

    /** Подсказка на видеокартах OpenComputers: годятся ли для рига. */
    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent e) {
        ItemStack s = e.getItemStack();
        if (s.isEmpty() || GpuInfo.isOwn(s)) return;
        int t = GpuInfo.tierOf(s);
        if (t <= 0) return;
        e.getToolTip().add(I18n.format("tooltip.mynukeopenmining.oc_gpu", t,
                String.format(Locale.ROOT, "%.2f", ModConfig.gpuCoinsPerMinute[t - 1])));
    }
}

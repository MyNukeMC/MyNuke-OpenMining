package ru.mynuke.openmining;

import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Locale;

public class ItemGpu extends Item {
    public final int tier;

    public ItemGpu(int tier) {
        this.tier = tier;
        setRegistryName(MyNukeOpenMining.MODID, "gpu_" + tier);
        setUnlocalizedName(MyNukeOpenMining.MODID + ".gpu_" + tier);
        setCreativeTab(ModContent.TAB);
        setMaxStackSize(1);
    }

    private static String f(double v) {
        return String.format(Locale.ROOT, "%.2f", v);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        int i = tier - 1;
        tooltip.add(I18n.format("tooltip.mynukeopenmining.gpu.tier", tier));
        tooltip.add(I18n.format("tooltip.mynukeopenmining.gpu.rate", f(ModConfig.gpuCoinsPerMinute[i])));
        tooltip.add(I18n.format("tooltip.mynukeopenmining.gpu.power", f(ModConfig.gpuPower[i])));
        tooltip.add(I18n.format("tooltip.mynukeopenmining.gpu.noise", ModConfig.gpuNoise[i]));
    }
}

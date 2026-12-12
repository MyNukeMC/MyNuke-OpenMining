package ru.mynuke.openmining;

import li.cil.oc.api.Manual;
import li.cil.oc.api.manual.PathProvider;
import li.cil.oc.api.prefab.ItemStackTabIconRenderer;
import li.cil.oc.api.prefab.ResourceContentProvider;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/**
 * Статьи в игровом руководстве OpenComputers.
 * Файлы: assets/mynukeopenmining/doc/<язык>/mynuke/*.md (язык: ru_ru, en_us; запасной — en_us).
 */
@SideOnly(Side.CLIENT)
public class ManualClient {
    private static final String ROOT = "%LANGUAGE%/mynuke/";

    public static void register() {
        Manual.addProvider(new ResourceContentProvider(MyNukeOpenMining.MODID, "doc/"));

        Manual.addProvider(new PathProvider() {
            @Override
            public String pathFor(ItemStack stack) {
                if (stack.isEmpty()) return null;
                if (stack.getItem() == ModContent.MINING_RIG_ITEM) return ROOT + "mining_rig.md";
                if (stack.getItem() == ModContent.ANTENNA_ITEM) return ROOT + "antenna.md";
                if (stack.getItem() instanceof ItemGpu) return ROOT + "gpu.md";
                return null;
            }

            @Override
            public String pathFor(World world, BlockPos pos) {
                Block b = world.getBlockState(pos).getBlock();
                if (b == ModContent.MINING_RIG) return ROOT + "mining_rig.md";
                if (b == ModContent.ANTENNA) return ROOT + "antenna.md";
                return null;
            }
        });

        Manual.addTab(new ItemStackTabIconRenderer(new ItemStack(ModContent.MINING_RIG_ITEM)),
                "mynukeopenmining.manual.tab", ROOT + "index.md");
    }
}

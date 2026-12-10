package ru.mynuke.openmining;

import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

@Mod.EventBusSubscriber(modid = MyNukeOpenMining.MODID)
public class ModContent {
    // Порядок важен: TAB должна быть создана раньше блоков и предметов.
    public static final CreativeTabs TAB = new CreativeTabs(MyNukeOpenMining.MODID) {
        @Override
        public ItemStack getTabIconItem() {
            return new ItemStack(Item.getItemFromBlock(MINING_RIG));
        }
    };

    public static final Block MINING_RIG = new BlockMiningRig();
    public static final Block ANTENNA = new BlockAntenna();
    public static final Item MINING_RIG_ITEM = new ItemBlock(MINING_RIG).setRegistryName(MINING_RIG.getRegistryName());
    public static final Item ANTENNA_ITEM = new ItemBlock(ANTENNA).setRegistryName(ANTENNA.getRegistryName());
    public static final Item[] GPU = new Item[ModConfig.GPU_TIERS];

    static {
        for (int i = 0; i < GPU.length; i++) GPU[i] = new ItemGpu(i + 1);
    }

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> e) {
        e.getRegistry().registerAll(MINING_RIG, ANTENNA);
        GameRegistry.registerTileEntity(TileMiningRig.class, new ResourceLocation(MyNukeOpenMining.MODID, "mining_rig"));
        GameRegistry.registerTileEntity(TileAntenna.class, new ResourceLocation(MyNukeOpenMining.MODID, "antenna"));
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> e) {
        e.getRegistry().registerAll(MINING_RIG_ITEM, ANTENNA_ITEM);
        e.getRegistry().registerAll(GPU);
    }

    /** Запоминаем ники, чтобы mybalance/mining_start работали для всех, кто хоть раз заходил. */
    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent e) {
        if (e.player instanceof EntityPlayerMP) {
            CoinData d = CoinData.get();
            if (d != null) d.remember(e.player.getUniqueID(), e.player.getName());
        }
    }
}

package ru.mynuke.openmining;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import org.apache.logging.log4j.Logger;

@Mod(modid = MyNukeOpenMining.MODID, name = "MyNuke OpenMining", version = "1.1.1",
        acceptedMinecraftVersions = "[1.12.2]",
        dependencies = "required-after:opencomputers")
public class MyNukeOpenMining {
    public static final String MODID = "mynukeopenmining";

    @Mod.Instance(MODID)
    public static MyNukeOpenMining instance;
    public static Logger LOGGER;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent e) {
        LOGGER = e.getModLog();
        ModConfig.load(e.getSuggestedConfigurationFile());
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent e) {
        NetworkRegistry.INSTANCE.registerGuiHandler(this, new GuiHandler());
        if (e.getSide().isClient()) {
            ManualClient.register(); // статьи в руководстве OpenComputers
        }
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent e) {
        // К этому моменту зарегистрированы предметы всех модов
        Shop.load(ModConfig.shopLines);
    }

    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent e) {
        e.registerServerCommand(new CommandMyCoin());
    }
}

package ru.mynuke.openmining;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler {
    public static final int RIG = 0;
    public static final int ANTENNA = 1;

    @Override
    public Object getServerGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        TileEntity te = world.getTileEntity(new BlockPos(x, y, z));
        if (id == RIG && te instanceof TileMiningRig) {
            return new ContainerMachine(player.inventory, te, ((TileMiningRig) te).cards, 4, 2, true);
        }
        if (id == ANTENNA && te instanceof TileAntenna) {
            return new ContainerMachine(player.inventory, te, ((TileAntenna) te).inv, 3, 3, false);
        }
        return null;
    }

    @Override
    public Object getClientGuiElement(int id, EntityPlayer player, World world, int x, int y, int z) {
        Object c = getServerGuiElement(id, player, world, x, y, z);
        if (c == null) return null;
        String key = id == RIG ? "tile.mynukeopenmining.mining_rig.name" : "tile.mynukeopenmining.antenna.name";
        return new GuiMachine((ContainerMachine) c, key);
    }
}

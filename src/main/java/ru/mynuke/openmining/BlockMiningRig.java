package ru.mynuke.openmining;

import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import javax.annotation.Nullable;

public class BlockMiningRig extends Block {
    public BlockMiningRig() {
        super(Material.IRON);
        setRegistryName(MyNukeOpenMining.MODID, "mining_rig");
        setUnlocalizedName(MyNukeOpenMining.MODID + ".mining_rig");
        setCreativeTab(ModContent.TAB);
        setHardness(3.0F);
        setResistance(10.0F);
        setSoundType(SoundType.METAL);
        setHarvestLevel("pickaxe", 1);
    }

    @Override
    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    @Nullable
    @Override
    public TileEntity createTileEntity(World world, IBlockState state) {
        return new TileMiningRig();
    }

    @Override
    public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player,
                                    EnumHand hand, EnumFacing facing, float hx, float hy, float hz) {
        if (!world.isRemote) {
            player.openGui(MyNukeOpenMining.instance, GuiHandler.RIG, world, pos.getX(), pos.getY(), pos.getZ());
        }
        return true;
    }

    @Override
    public void breakBlock(World world, BlockPos pos, IBlockState state) {
        TileEntity te = world.getTileEntity(pos);
        if (te instanceof TileMiningRig && !world.isRemote) ((TileMiningRig) te).onBroken();
        super.breakBlock(world, pos, state);
    }
}

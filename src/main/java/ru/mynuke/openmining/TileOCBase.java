package ru.mynuke.openmining;

import li.cil.oc.api.Network;
import li.cil.oc.api.network.Environment;
import li.cil.oc.api.network.Message;
import li.cil.oc.api.network.Node;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;

/** База для блоков-компонентов OpenComputers. Вся логика выполняется только на серверной стороне. */
public abstract class TileOCBase extends TileEntity implements Environment, ITickable {
    protected Node node;
    private boolean joined = false;

    @Override
    public Node node() {
        return node;
    }

    @Override
    public void onConnect(Node n) {
    }

    @Override
    public void onDisconnect(Node n) {
    }

    @Override
    public void onMessage(Message message) {
    }

    @Override
    public void update() {
        if (world == null || world.isRemote) return;
        if (!joined) {
            joined = true;
            Network.joinOrCreateNetwork(this);
        }
        serverTick();
    }

    protected abstract void serverTick();

    private void removeNode() {
        if (node != null && world != null && !world.isRemote) node.remove();
    }

    @Override
    public void onChunkUnload() {
        super.onChunkUnload();
        removeNode();
    }

    @Override
    public void invalidate() {
        super.invalidate();
        removeNode();
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        if (node != null && nbt.hasKey("oc:node")) node.load(nbt.getCompoundTag("oc:node"));
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        if (node != null) {
            NBTTagCompound t = new NBTTagCompound();
            node.save(t);
            nbt.setTag("oc:node", t);
        }
        return nbt;
    }
}

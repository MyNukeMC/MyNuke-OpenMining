package ru.mynuke.openmining;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

/** Универсальный контейнер: сетка слотов машины + инвентарь игрока. */
public class ContainerMachine extends Container {
    private final TileEntity tile;
    private final int machineSlots;

    public ContainerMachine(InventoryPlayer inv, TileEntity tile, IItemHandler handler, int cols, int rows, boolean insertable) {
        this.tile = tile;
        this.machineSlots = cols * rows;
        int x0 = 8 + (9 - cols) * 9;
        int y0 = 20;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int i = r * cols + c;
                int x = x0 + c * 18, y = y0 + r * 18;
                if (insertable) {
                    addSlotToContainer(new SlotItemHandler(handler, i, x, y));
                } else {
                    addSlotToContainer(new SlotItemHandler(handler, i, x, y) {
                        @Override
                        public boolean isItemValid(ItemStack stack) {
                            return false;
                        }
                    });
                }
            }
        }
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 9; c++) {
                addSlotToContainer(new Slot(inv, c + r * 9 + 9, 8 + c * 18, 84 + r * 18));
            }
        }
        for (int c = 0; c < 9; c++) {
            addSlotToContainer(new Slot(inv, c, 8 + c * 18, 142));
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return !tile.isInvalid() && player.getDistanceSq(tile.getPos()) <= 64.0;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = inventorySlots.get(index);
        if (slot != null && slot.getHasStack()) {
            ItemStack stack = slot.getStack();
            result = stack.copy();
            if (index < machineSlots) {
                if (!mergeItemStack(stack, machineSlots, inventorySlots.size(), true)) return ItemStack.EMPTY;
            } else if (!mergeItemStack(stack, 0, machineSlots, false)) {
                return ItemStack.EMPTY;
            }
            if (stack.isEmpty()) slot.putStack(ItemStack.EMPTY);
            else slot.onSlotChanged();
        }
        return result;
    }
}

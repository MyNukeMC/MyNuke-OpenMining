package ru.mynuke.openmining;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.Slot;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/** GUI без внешних текстур: фон и слоты рисуются кодом. */
@SideOnly(Side.CLIENT)
public class GuiMachine extends GuiContainer {
    private final String titleKey;

    public GuiMachine(ContainerMachine container, String titleKey) {
        super(container);
        this.titleKey = titleKey;
        this.xSize = 176;
        this.ySize = 166;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        super.drawScreen(mouseX, mouseY, partialTicks);
        renderHoveredToolTip(mouseX, mouseY);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        int l = guiLeft, t = guiTop;
        drawRect(l, t, l + xSize, t + ySize, 0xFF101010);
        drawRect(l + 1, t + 1, l + xSize - 1, t + ySize - 1, 0xFFC6C6C6);
        for (Slot s : inventorySlots.inventorySlots) {
            int x = l + s.xPos - 1, y = t + s.yPos - 1;
            drawRect(x, y, x + 18, y + 18, 0xFF373737);
            drawRect(x + 1, y + 1, x + 17, y + 17, 0xFF8B8B8B);
        }
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        fontRenderer.drawString(I18n.format(titleKey), 8, 6, 0x404040);
        fontRenderer.drawString(I18n.format("container.inventory"), 8, 72, 0x404040);
    }
}

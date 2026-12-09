package io.github.xfacthd.microredstone.client.screen.microchip;

import io.github.xfacthd.microredstone.client.util.ScreenUtils;
import io.github.xfacthd.microredstone.common.MRContent;
import io.github.xfacthd.microredstone.common.menu.MicrochipMenu;
import io.github.xfacthd.microredstone.common.util.Utils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public final class MicrochipScreen extends AbstractContainerScreen<MicrochipMenu> {
    private static final Identifier BACKGROUND = Utils.id("textures/gui/microchip.png");

    private final ItemStack icStack = new ItemStack(MRContent.ITEM_INTEGRATED_CIRCUIT);

    public MicrochipScreen(MicrochipMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);
        graphics.blit(GuiPipeline.TEXTURED, BACKGROUND, leftPos, topPos, 0, 0, imageWidth, imageHeight, 256, 256);
    }

    @Override
    protected void updateSlotWidgets() {
        List<SlotWidget> widgets = new ArrayList<>();
        for (Slot slot : menu.slots) {
            if (slot == menu.getCircuitSlot()) {
                widgets.add(new SlotWidget(slot, minecraft, imageWidth, leftPos, topPos, SlotWidget.defaultTooltip(minecraft)) {
                    @Override
                    protected void extractWidgetRenderState(GuiGraphicsExtractor graphics) {
                        super.extractWidgetRenderState(graphics);
                        if (!slot.hasItem()) {
                            ScreenUtils.submitTransparentFakeItem(graphics, icStack, slot.x, slot.y);
                        }
                    }
                });
            } else {
                widgets.add(new SlotWidget(slot, minecraft, imageWidth, leftPos, topPos, SlotWidget.defaultTooltip(minecraft)));
            }
        }
        setSlotWidgets(widgets);
    }
}

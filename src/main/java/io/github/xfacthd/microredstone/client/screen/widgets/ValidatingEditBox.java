package io.github.xfacthd.microredstone.client.screen.widgets;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;
import net.minecraft.util.TriState;
import org.jspecify.annotations.Nullable;

public class ValidatingEditBox extends EditBox {
    private final Validator validator;
    private boolean alignRight = false;
    private boolean wasFocusedNonEmpty = false;

    public ValidatingEditBox(Font font, int width, int height, Validator validator, String defaultValue) {
        this(font, 0, 0, width, height, validator, null, defaultValue);
    }

    public ValidatingEditBox(Font font, int x, int y, int width, int height, Validator validator, String defaultValue) {
        this(font, x, y, width, height, validator, null, defaultValue);
    }

    public ValidatingEditBox(Font font, int x, int y, int width, int height, Validator validator, @Nullable ValidatingEditBox prevEditBox, String defaultValue) {
        super(font, x, y, width, height, prevEditBox, Component.empty());
        this.validator = validator;
        if (prevEditBox == null) {
            setValue(defaultValue);
        }
    }

    @Override
    public void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractWidgetRenderState(graphics, mouseX, mouseY, partialTick);

        boolean focusedNonEmpty = isFocused() && !getValue().isEmpty();
        if ((focusedNonEmpty || wasFocusedNonEmpty) && !isInputValid()) {
            graphics.outline(getX(), getY(), getWidth(), getHeight(), 0xFFFF0000);

            Component tooltip;
            if (isMouseOver(mouseX, mouseY) && (tooltip = validator.getInvalidValueTooltip()) != null) {
                graphics.setTooltipForNextFrame(tooltip, mouseX, mouseY);
            }
        }
        wasFocusedNonEmpty |= focusedNonEmpty;
    }

    @Override
    public void setValue(String value) {
        if (validator.validate(value) != TriState.FALSE) {
            super.setValue(value);
        }
    }

    @Override
    public void insertText(String input) {
        if (validator.validate(input) != TriState.FALSE) {
            super.insertText(input);
        }
    }

    public String getTrimmedValue() {
        return getValue().trim();
    }

    public boolean isInputValid() {
        return validator.validate(getValue()) == TriState.TRUE;
    }

    public void clearInvalidState() {
        wasFocusedNonEmpty = false;
    }

    public void setTextAlignment(TextAlignment alignment) {
        setCentered(alignment == TextAlignment.CENTER);
        alignRight = alignment == TextAlignment.RIGHT;
        updateTextPosition();
    }

    @Override
    public void setCentered(boolean centered) {
        super.setCentered(centered);
        if (centered) {
            alignRight = false;
        }
    }

    @Override
    protected void updateTextPosition() {
        if (alignRight) {
            String text = font.plainSubstrByWidth(getValue().substring(displayPos), getInnerWidth());
            textX = getX() + getWidth() - (isBordered() ? 4 : 0) - font.width(text);
            textY = isBordered() ? getY() + (height - 8) / 2 : getY();
        } else {
            super.updateTextPosition();
        }
    }

    @Override
    public boolean microredstone$forceIBeamCursor() {
        return alignRight;
    }

    @FunctionalInterface
    public interface Validator {
        TriState validate(String value);

        default @Nullable Component getInvalidValueTooltip() {
            return null;
        }
    }

    public enum TextAlignment {
        LEFT,
        CENTER,
        RIGHT
    }
}

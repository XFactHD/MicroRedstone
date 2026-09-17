package io.github.xfacthd.microredstone.client.util;

import com.mojang.blaze3d.platform.InputConstants;
import org.jspecify.annotations.Nullable;

public record ArrowKey(Direction dir, long startTime) {
    public enum Direction {
        UP(0, -1),
        DOWN(0, 1),
        LEFT(-1, 0),
        RIGHT(1, 0);

        private final int xDiff;
        private final int yDiff;

        Direction(int xDiff, int yDiff) {
            this.xDiff = xDiff;
            this.yDiff = yDiff;
        }

        public int getDiffX() {
            return xDiff;
        }

        public int getDiffY() {
            return yDiff;
        }

        public static @Nullable Direction of(int keyCode) {
            return switch (keyCode) {
                case InputConstants.KEY_UP -> UP;
                case InputConstants.KEY_DOWN -> DOWN;
                case InputConstants.KEY_LEFT -> LEFT;
                case InputConstants.KEY_RIGHT -> RIGHT;
                default -> null;
            };
        }
    }
}

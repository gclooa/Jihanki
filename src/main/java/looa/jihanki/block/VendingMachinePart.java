package looa.jihanki.block;

import net.minecraft.util.StringIdentifiable;

public enum VendingMachinePart implements StringIdentifiable {
    BOTTOM_LEFT(0, 0),
    BOTTOM_RIGHT(1, 0),
    MIDDLE_LEFT(0, 1),
    MIDDLE_RIGHT(1, 1),
    TOP_LEFT(0, 2),
    TOP_RIGHT(1, 2);

    public final int x;
    public final int y;

    VendingMachinePart(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String asString() {
        return name().toLowerCase();
    }
}
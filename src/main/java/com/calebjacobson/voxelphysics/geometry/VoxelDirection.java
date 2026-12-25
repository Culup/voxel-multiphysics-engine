package com.calebjacobson.voxelphysics.geometry;

public enum VoxelDirection {
    POSITIVE_X(1, 0, 0),
    NEGATIVE_X(-1, 0, 0),
    POSITIVE_Y(0, 1, 0),
    NEGATIVE_Y(0, -1, 0),
    POSITIVE_Z(0, 0, 1),
    NEGATIVE_Z(0, 0, -1);

    private final int xOffset;
    private final int yOffset;
    private final int zOffset;

    private VoxelDirection(int x, int y, int z) {
        xOffset = x;
        yOffset = y;
        zOffset = z;
    }

    public int xOffset() {
        return xOffset;
    }
    public int yOffset() {
        return yOffset;
    }
    public int zOffset() {
        return zOffset;
    }

    public VoxelDirection opposite() {
        return switch (this) {
            case POSITIVE_X -> NEGATIVE_X;
            case NEGATIVE_X -> POSITIVE_X;
            case POSITIVE_Y -> NEGATIVE_Y;
            case NEGATIVE_Y -> POSITIVE_Y;
            case POSITIVE_Z -> NEGATIVE_Z;
            case NEGATIVE_Z -> POSITIVE_Z;
        };
    }
}

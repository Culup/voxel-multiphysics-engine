package com.calebjacobson.voxelphysics.geometry;

import static com.calebjacobson.voxelphysics.util.Preconditions.requireNonNull;

/**
 * Represents an immutable position in a three-dimensional voxel grid.
 * Coordinates are integer grid indices rather than physical distances.
 *
 * @param x the coordinate along the x-axis
 * @param y the coordinate along the y-axis
 * @param z the coordinate along the z-axis
 */
public record VoxelPosition(int x, int y, int z) {

    /**
     * Creates a new voxel position relative to this position.
     *
     * @param xOffset the displacement along the x-axis in grid cells
     * @param yOffset the displacement along the y-axis in grid cells
     * @param zOffset the displacement along the z-axis in grid cells
     * @return the resulting position without modifying this position
     */
    public VoxelPosition offset(int xOffset, int yOffset, int zOffset) {
        return new VoxelPosition(x + xOffset, y + yOffset, z + zOffset);
    }

    /**
     * Creates a new voxel position relative to this position.
     *
     * @param dir the VoxelDirection
     * @return the resulting position without modifying this position
     */
    public VoxelPosition offset(VoxelDirection dir) {
        requireNonNull(dir, "Voxel Direction");
        return offset(dir.xOffset(), dir.yOffset(), dir.zOffset());
    }
}

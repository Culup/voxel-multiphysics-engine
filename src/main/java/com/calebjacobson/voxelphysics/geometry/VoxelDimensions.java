package com.calebjacobson.voxelphysics.geometry;

import static com.calebjacobson.voxelphysics.util.Preconditions.requireNonNull;
import static com.calebjacobson.voxelphysics.util.Preconditions.requirePositiveFinite;

public record VoxelDimensions(double xLength, double yLength, double zLength) {
    public VoxelDimensions {
        requirePositiveFinite(xLength, "X Length");
        requirePositiveFinite(yLength, "Y Length");
        requirePositiveFinite(zLength, "Z Length");
    }

    public double volume() {
        return xLength * yLength * zLength;
    }
    public double faceArea(VoxelDirection dir) {
        requireNonNull(dir, "Voxel Direction");
        return switch(dir) {
            case POSITIVE_X, NEGATIVE_X -> yLength * zLength;
            case POSITIVE_Y, NEGATIVE_Y -> xLength * zLength;
            case POSITIVE_Z, NEGATIVE_Z -> xLength * yLength;
        };
    }
    public double distanceToFace(VoxelDirection dir) {
        requireNonNull(dir, "Voxel Direction");
        return switch(dir) {
            case POSITIVE_X, NEGATIVE_X -> xLength / 2;
            case POSITIVE_Y, NEGATIVE_Y -> yLength / 2;
            case POSITIVE_Z, NEGATIVE_Z -> zLength / 2;
        };
    }
}

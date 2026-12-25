package com.calebjacobson.voxelphysics.grid;

import com.calebjacobson.voxelphysics.geometry.VoxelDimensions;
import com.calebjacobson.voxelphysics.geometry.VoxelPosition;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

import static com.calebjacobson.voxelphysics.util.Preconditions.requireNonNull;

public class VoxelGrid<T> {
    private final VoxelDimensions dimensions;
    private final Map<VoxelPosition, T> gridMap = new HashMap<>();

    public VoxelGrid(VoxelDimensions dimensions) {
        this.dimensions = requireNonNull(dimensions, "Voxel Dimensions");
    }

    public void set(VoxelPosition pos, T cell) {
        requireNonNull(pos, "Voxel Position");
        requireNonNull(cell, "Cell");
        gridMap.put(pos, cell);
    }
    public void set(int x, int y, int z, T cell) {
        set(new VoxelPosition(x, y, z), cell);
    }
    public T get(VoxelPosition pos) {
        requireNonNull(pos, "Voxel Position");
        return gridMap.get(pos);
    }
    public T get(int x, int y, int z) {
        return get(new VoxelPosition(x, y, z));
    }
    public T remove(VoxelPosition pos) {
        requireNonNull(pos, "Voxel Position");
        return gridMap.remove(pos);
    }
    public T remove(int x, int y, int z) {
        return remove(new VoxelPosition(x, y, z));
    }
    public boolean contains(VoxelPosition pos) {
        requireNonNull(pos, "Voxel Position");
        return gridMap.containsKey(pos);
    }
    public boolean contains(int x, int y, int z) {
        return contains(new VoxelPosition(x, y, z));
    }
    public int size() {
        return gridMap.size();
    }
    public boolean isEmpty() {
        return gridMap.isEmpty();
    }
    public void clear() {
        gridMap.clear();
    }
    public VoxelDimensions getDimensions() {
        return dimensions;
    }

    public void forEach(BiConsumer<VoxelPosition, T> action) {
        requireNonNull(action, "For Each Action");
        gridMap.forEach(action);
    }
}

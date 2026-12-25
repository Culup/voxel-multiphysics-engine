package com.calebjacobson.voxelphysics.thermal;

import com.calebjacobson.voxelphysics.geometry.VoxelPosition;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.calebjacobson.voxelphysics.util.Preconditions.*;

public class HeatSourceRegistry {
    private final Map<VoxelPosition, List<HeatSource>> sources = new HashMap<>();

    public void add(VoxelPosition pos, HeatSource source) {
        requireNonNull(pos, "Voxel Position");
        requireNonNull(source, "Heat Source");
        sources.computeIfAbsent(pos, k -> new ArrayList<>()).add(source);
    }
    public boolean remove(VoxelPosition pos, HeatSource source) {
        requireNonNull(pos, "Voxel Position");
        requireNonNull(source, "Heat Source");
        List<HeatSource> sourcesAtPosition = sources.get(pos);
        if(sourcesAtPosition == null) {
            return false;
        }
        boolean removed = sourcesAtPosition.remove(source);
        if(sourcesAtPosition.isEmpty()) {
            sources.remove(pos);
        }
        return removed;
    }

    public double totalVolumetricHeatGeneration(
            VoxelPosition pos, double temperature, double time) {
        requireNonNull(pos, "Voxel Position");
        requireNonNegativeFinite(temperature, "Temperature");
        requireNonNegativeFinite(time, "Time");
        double totalPowerDensity = 0;
        for(HeatSource source : sources.getOrDefault(pos, List.of())) {
            totalPowerDensity += requireFinite(source.volumetricHeatGeneration(pos, temperature, time), "Power Density");
        }
        return requireFinite(totalPowerDensity, "Total Power Density");
    }
}

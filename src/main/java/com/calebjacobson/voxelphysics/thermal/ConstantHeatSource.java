package com.calebjacobson.voxelphysics.thermal;

import com.calebjacobson.voxelphysics.geometry.VoxelPosition;

import static com.calebjacobson.voxelphysics.util.Preconditions.requireFinite;

public record ConstantHeatSource(double powerDensity) implements  HeatSource{
    public ConstantHeatSource {
        requireFinite(powerDensity, "Power Density");
    }

    @Override
    public double volumetricHeatGeneration(VoxelPosition position, double temperature, double time) {
        return powerDensity;
    }
}

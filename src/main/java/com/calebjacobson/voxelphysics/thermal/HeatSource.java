package com.calebjacobson.voxelphysics.thermal;

import com.calebjacobson.voxelphysics.geometry.VoxelPosition;

@FunctionalInterface
public interface HeatSource {

    /**
     * @param position the voxel grid coordinates
     * @param temperature the local temperature in K
     * @param time elapsed simulation time in seconds
     * @return finite volumetric heat generation in W/m^3, with positive values generating heat and negative values extracting it
     */
    double volumetricHeatGeneration(VoxelPosition position, double temperature, double time);
}

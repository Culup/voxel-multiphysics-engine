package com.calebjacobson.voxelphysics.thermal;

import com.calebjacobson.voxelphysics.geometry.VoxelDimensions;
import com.calebjacobson.voxelphysics.geometry.VoxelDirection;
import com.calebjacobson.voxelphysics.geometry.VoxelPosition;
import com.calebjacobson.voxelphysics.grid.VoxelGrid;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.calebjacobson.voxelphysics.util.Preconditions.*;

public class ThermalSolver  {

    private static final List<VoxelDirection> NEIGHBOR_DIRECTIONS = List.of(
            VoxelDirection.POSITIVE_X,
            VoxelDirection.POSITIVE_Y,
            VoxelDirection.POSITIVE_Z
    );

    public void step(VoxelGrid<ThermalCell> grid, double timeStep) {
        requireNonNull(grid, "Voxel Grid");
        requireNonNegativeFinite(timeStep, "Time Step");
        Map<VoxelPosition, Double> accumulatedEnergy = new HashMap<>();
        Map<VoxelPosition, Double> accumulatedConductance = new HashMap<>();
        VoxelDimensions dimensions = grid.getDimensions();
        double volume = requirePositiveFinite(dimensions.volume(), "Volume");
        grid.forEach((pos, cell) -> {
            for(VoxelDirection dir : NEIGHBOR_DIRECTIONS) {
                VoxelPosition neighborPos = pos.offset(dir);
                ThermalCell neighborCell = grid.get(neighborPos);
                if(neighborCell == null) {
                    continue;
                }
                double faceArea = dimensions.faceArea(dir);
                double distance = dimensions.distanceToFace(dir);
                double conductance = requireFinite(ThermalConduction.thermalConductance(cell, neighborCell, faceArea, distance, distance), "Conductance");
                double transferredEnergy = requireFinite(conductance * (cell.getTemperature() - neighborCell.getTemperature()) * timeStep, "Transferred Energy");
                accumulatedEnergy.merge(pos, -transferredEnergy, Double::sum);
                accumulatedEnergy.merge(neighborPos, transferredEnergy, Double::sum);
                accumulatedConductance.merge(pos, conductance, Double::sum);
                accumulatedConductance.merge(neighborPos, conductance, Double::sum);
            }
        });
        if(maximumStableTimeStep(grid, accumulatedConductance, volume) < timeStep) {
            throw new IllegalArgumentException("Time step is too large");
        }
        accumulatedEnergy.forEach((pos, energy) -> {
            requireFinite(energy, "Accumulated Energy");
            ThermalCell cell = grid.get(pos);
            requireNonNegativeFinite(cell.getTemperature()
                    + energy/cell.totalHeatCapacity(volume), "New Temperature");
        });
        accumulatedEnergy.forEach((pos, energy) -> {
            grid.get(pos).addEnergy(energy, volume);
        });
    }

    private double maximumStableTimeStep(VoxelGrid<ThermalCell> grid,
                                         Map<VoxelPosition, Double> accumulatedConductance,
                                         double volume) {
        double minimumStep = Double.POSITIVE_INFINITY;
        for(Map.Entry<VoxelPosition, Double> entry
            : accumulatedConductance.entrySet()) {
            requireNonNegativeFinite(entry.getValue(), "Accumulated Conductance");
            if(entry.getValue() == 0) {
                continue;
            }
            ThermalCell cell = grid.get(entry.getKey());
            minimumStep = Math.min(minimumStep, cell.totalHeatCapacity(volume) / entry.getValue());
        }
        return minimumStep;
    }
}

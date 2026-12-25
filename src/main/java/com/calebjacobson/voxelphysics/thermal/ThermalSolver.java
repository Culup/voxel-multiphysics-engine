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

    private static final class StepAccumulator {
        private final Map<VoxelPosition, Double> energy = new HashMap<>();
        private final Map<VoxelPosition, Double> conductance = new HashMap<>();

        private void addEnergy(VoxelPosition pos, double energy) {
            this.energy.merge(pos, energy, Double::sum);
        }
        private void addConductance(VoxelPosition pos, double conductance) {
            this.conductance.merge(pos, conductance, Double::sum);
        }
    }

    public void step(
            VoxelGrid<ThermalCell> grid,
            HeatSourceRegistry heatSources,
            double time,
            double timeStep) {
        requireNonNull(grid, "Voxel Grid");
        requireNonNull(heatSources, "Heat Sources");
        requireNonNegativeFinite(time, "Time");
        requireNonNegativeFinite(timeStep, "Time Step");
        StepAccumulator accumulator = new StepAccumulator();
        VoxelDimensions dimensions = grid.getDimensions();
        double volume = requirePositiveFinite(dimensions.volume(), "Volume");

        grid.forEach((pos, cell) -> {
            double totalEnergyGeneration = requireFinite(heatSources.totalVolumetricHeatGeneration(pos, cell.getTemperature(), time)
                    * volume * timeStep, "Total Energy Generation");
            accumulator.addEnergy(pos, totalEnergyGeneration);

            accumulateConduction(grid, pos, cell, timeStep, accumulator);
        });

        if(maximumStableTimeStep(grid, accumulator.conductance, volume) < timeStep) {
            throw new IllegalArgumentException("Time step is too large");
        }

        validateEnergyChanges(grid, accumulator.energy, volume);

        accumulator.energy.forEach((pos, energy) -> {
            grid.get(pos).addEnergy(energy, volume);
        });

    }

    private void accumulateConduction(VoxelGrid<ThermalCell> grid,
                                      VoxelPosition pos,
                                      ThermalCell cell,
                                      double timeStep,
                                      StepAccumulator accumulator) {
        VoxelDimensions dimensions = grid.getDimensions();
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
            accumulator.addEnergy(pos, -transferredEnergy);
            accumulator.addEnergy(neighborPos, transferredEnergy);
            accumulator.addConductance(pos, conductance);
            accumulator.addConductance(neighborPos, conductance);
        }
    }

    private void validateEnergyChanges(VoxelGrid<ThermalCell> grid,
                                       Map<VoxelPosition, Double> accumulatedEnergy,
                                       double volume) {
        accumulatedEnergy.forEach((pos, energy) -> {
            grid.get(pos).temperatureAfterEnergyChange(energy, volume);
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

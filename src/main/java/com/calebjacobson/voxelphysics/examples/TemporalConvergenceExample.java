package com.calebjacobson.voxelphysics.examples;

import com.calebjacobson.voxelphysics.geometry.VoxelDimensions;
import com.calebjacobson.voxelphysics.geometry.VoxelPosition;
import com.calebjacobson.voxelphysics.grid.VoxelGrid;
import com.calebjacobson.voxelphysics.materials.ThermalMaterial;
import com.calebjacobson.voxelphysics.thermal.ThermalCell;
import com.calebjacobson.voxelphysics.thermal.ThermalSolver;

public class TemporalConvergenceExample {
    public static void main(String[] args) {
        for(double i = 10; i >= 0.15625; i/=2) {
            System.out.println(runSimulation(i));
        }
    }

    private static double runSimulation(double timeStep) {
        ThermalMaterial testMaterial = new ThermalMaterial(
                "Test Material", 1000, 500, 50);
        VoxelDimensions dimensions = new VoxelDimensions(0.1, 0.1, 0.1);
        VoxelGrid<ThermalCell> grid = new VoxelGrid<>(dimensions);
        VoxelPosition pos = new VoxelPosition(0,0,0);
        grid.set(pos, new ThermalCell(500, testMaterial));
        grid.set(new VoxelPosition(1,0,0), new ThermalCell(300, testMaterial));
        ThermalSolver solver = new ThermalSolver();
        double simDuration = 100;
        double elapsedTime = 0;
        double absoluteError = 0;
        for(int i = 1; i <= simDuration/timeStep; i++) {
            solver.step(grid, timeStep);
            elapsedTime = i * timeStep;
            double analyticalTemp = 400 + 100 * Math.exp(-0.02 * elapsedTime);
            absoluteError = Math.abs(grid.get(pos).getTemperature() - analyticalTemp);
//            System.out.printf("Time Step: %d%n", i);
//            System.out.printf("Elapsed time: %.3f s%n", elapsedTime);
//            System.out.printf("Numerical temperature: %.2f K%n", grid.get(pos).getTemperature());
//            System.out.printf("Analytical temperature: %.2f K%n", analyticalTemp);
//            System.out.printf("Absolute error: %.6f K%n", absoluteError);
        }
        return absoluteError;
    }
}

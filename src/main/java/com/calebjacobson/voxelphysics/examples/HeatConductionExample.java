package com.calebjacobson.voxelphysics.examples;

import com.calebjacobson.voxelphysics.geometry.VoxelDimensions;
import com.calebjacobson.voxelphysics.geometry.VoxelPosition;
import com.calebjacobson.voxelphysics.grid.VoxelGrid;
import com.calebjacobson.voxelphysics.materials.ThermalMaterial;
import com.calebjacobson.voxelphysics.thermal.ThermalCell;
import com.calebjacobson.voxelphysics.thermal.ThermalSolver;

public class HeatConductionExample {
    public static void main(String[] args) {
        ThermalMaterial testMaterial = new ThermalMaterial(
                "Test Material", 1000, 500, 50);
        VoxelDimensions dimensions = new VoxelDimensions(0.1, 0.1, 0.1);
        VoxelGrid<ThermalCell> grid = new VoxelGrid<>(dimensions);
        grid.set(new VoxelPosition(0,0,0), new ThermalCell(500, testMaterial));
        grid.set(new VoxelPosition(1,0,0), new ThermalCell(300, testMaterial));
        grid.set(new VoxelPosition(2,0,0), new ThermalCell(300, testMaterial));
        ThermalSolver solver = new ThermalSolver();
        printTemperatures(grid);
        double timeStep = 1;
        double simDuration = 1000;
        for(int i = 1; i <= simDuration; i++) {
            solver.step(grid, timeStep);
            if(i % 100 == 0) {
                printTemperatures(grid);
            }
        }

    }

    private static void printTemperatures(VoxelGrid<ThermalCell> grid) {
        grid.forEach((pos, cell) -> {
            System.out.printf("Temperature: %.3f K%n", cell.getTemperature());
        });
    }
}

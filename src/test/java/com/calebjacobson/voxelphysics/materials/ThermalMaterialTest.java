package com.calebjacobson.voxelphysics.materials;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ThermalMaterialTest {

    private static final String VALID_NAME = "Test Material";
    private static final double VALID_DENSITY = 1000;
    private static final double VALID_SPECIFIC_HEAT_CAPACITY = 500;
    private static final double VALID_CONDUCTIVITY = 50;


    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "  ", "\t", "\n"})
    void rejectsInvalidName(String name) {
        assertThrows(IllegalArgumentException.class, () -> {
            new ThermalMaterial(name, VALID_DENSITY, VALID_SPECIFIC_HEAT_CAPACITY, VALID_CONDUCTIVITY);
        });
    }
    @ParameterizedTest
    @ValueSource(doubles = {-1000, 0, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NaN})
    void rejectsInvalidDensity(double density) {
        assertThrows(IllegalArgumentException.class, () -> {
            new ThermalMaterial(VALID_NAME, density, VALID_SPECIFIC_HEAT_CAPACITY, VALID_CONDUCTIVITY);
        });
    }
    @ParameterizedTest
    @ValueSource(doubles = {-1000, 0, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NaN})
    void rejectsInvalidSpecificHeatCapacity(double specificHeatCapacity) {
        assertThrows(IllegalArgumentException.class, () -> {
            new ThermalMaterial(VALID_NAME, VALID_DENSITY, specificHeatCapacity, VALID_CONDUCTIVITY);
        });
    }
    @ParameterizedTest
    @ValueSource(doubles = {-1000, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NaN})
    void rejectsInvalidThermalConductivity(double conductivity) {
        assertThrows(IllegalArgumentException.class, () -> {
            new ThermalMaterial(VALID_NAME, VALID_DENSITY, VALID_SPECIFIC_HEAT_CAPACITY, conductivity);
        });
    }
    @Test
    void allowsZeroThermalConductivity() {
        double conductivity = 0;
        double expectedDiffusivity = 0;
        ThermalMaterial testMaterial = new ThermalMaterial(VALID_NAME, VALID_DENSITY, VALID_SPECIFIC_HEAT_CAPACITY, conductivity);
        assertEquals(expectedDiffusivity, testMaterial.thermalDiffusivity(), 1e-15);
    }

    @Test
    void calculatesThermalDiffusivity() {
        double expectedDiffusivity = 0.0001;
        ThermalMaterial testMaterial = new ThermalMaterial(VALID_NAME, VALID_DENSITY, VALID_SPECIFIC_HEAT_CAPACITY, VALID_CONDUCTIVITY);
        double epsilon = expectedDiffusivity * 1e-6;
        assertEquals(expectedDiffusivity, testMaterial.thermalDiffusivity(), epsilon);
    }
}

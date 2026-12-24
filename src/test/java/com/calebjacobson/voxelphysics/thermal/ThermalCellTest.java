package com.calebjacobson.voxelphysics.thermal;

import com.calebjacobson.voxelphysics.materials.ThermalMaterial;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ThermalCellTest {

    private static final ThermalMaterial VALID_MATERIAL = new ThermalMaterial("Test Material", 1000, 500, 50);
    private static final double VALID_VOLUME = 0.002;
    private static final double VALID_INITIAL_TEMPERATURE = 300;
    private static final double TEMPERATURE_TOLERANCE = 1e-9;

    @Nested
    class ConstructorTests {
        @ParameterizedTest
        @ValueSource(doubles = {0, -0.002, Double.NaN, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY})
        void rejectsInvalidVolume(double volume) {
            assertThrows(IllegalArgumentException.class, () -> {
                new ThermalCell(volume, VALID_INITIAL_TEMPERATURE, VALID_MATERIAL);
            });
        }
        @ParameterizedTest
        @ValueSource(doubles = {-300, Double.NaN, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY})
        void rejectsInvalidTemperature(double temperature) {
            assertThrows(IllegalArgumentException.class, () -> {
                new ThermalCell(VALID_VOLUME, temperature, VALID_MATERIAL);
            });
        }
        @Test
        void rejectsNullMaterial() {
            assertThrows(IllegalArgumentException.class, () -> {
                new ThermalCell(VALID_VOLUME, VALID_INITIAL_TEMPERATURE, null);
            });
        }
        @Test
        void initializesCellCorrectly() {
            ThermalCell testCell = new ThermalCell(VALID_VOLUME, 0, VALID_MATERIAL);
            assertEquals(0.0, testCell.getTemperature());
            assertEquals(VALID_VOLUME, testCell.getVolume());
            assertEquals(VALID_MATERIAL, testCell.getMaterial());
        }
    }
    @Nested
    class ThermalBehaviorTests {
        private ThermalCell testCell;

        @BeforeEach
        void setUp() {
            testCell = new ThermalCell(VALID_VOLUME, VALID_INITIAL_TEMPERATURE, VALID_MATERIAL);
        }

        @Test
        void calculatesMass() {
            double expectedMass = 2;
            double epsilon = expectedMass * 1e-6;
            assertEquals(expectedMass, testCell.mass(), epsilon);
        }
        @Test
        void calculatesTotalHeatCapacity() {
            double expectedTotalHeatCapacity = 1000;
            double epsilon = expectedTotalHeatCapacity * 1e-6;
            assertEquals(expectedTotalHeatCapacity, testCell.totalHeatCapacity(), epsilon);
        }

        @ParameterizedTest
        @CsvSource({
                "5000, 305",
                "-5000, 295",
                "0, 300",
                "-300000, 0",
        })
        void updatesTemperatureCorrectly(double energy, double expectedTemperature) {
            testCell.addEnergy(energy);
            assertEquals(expectedTemperature, testCell.getTemperature(), TEMPERATURE_TOLERANCE);
        }
        @ParameterizedTest
        @ValueSource(doubles = {-400000, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY})
        void rejectsInvalidEnergy(double energy) {
            assertThrows(IllegalArgumentException.class, () -> {
                testCell.addEnergy(energy);
            });
            assertEquals(VALID_INITIAL_TEMPERATURE, testCell.getTemperature(), TEMPERATURE_TOLERANCE);
        }
    }
}

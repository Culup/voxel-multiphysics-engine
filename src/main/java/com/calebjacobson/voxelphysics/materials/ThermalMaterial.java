package com.calebjacobson.voxelphysics.materials;

import static com.calebjacobson.voxelphysics.util.Preconditions.*;

/**
 * Represents the immutable thermal properties of a homogeneous material.
 * Material properties are assumed to remain constant with temperature
 * and pressure, with no phase transitions.
 *
 * @param name the non-null, non-blank material name
 * @param density the mass density in kg/m³; finite and positive
 * @param specificHeatCapacity the specific heat capacity in J/(kg·K);
 *                             finite and positive
 * @param thermalConductivity the thermal conductivity in W/(m·K);
 *                            finite and non-negative
 */
public record ThermalMaterial(String name, double density, double specificHeatCapacity, double thermalConductivity) {
    /**
     * Validates and constructs a thermal material.
     * @throws IllegalArgumentException if any material property
     *         violates its defined constraints
     */
    public ThermalMaterial {
        requirePositiveFinite(density, "Density");
        requirePositiveFinite(specificHeatCapacity, "Specific Heat Capacity");
        requireNonNegativeFinite(thermalConductivity, "Thermal Conductivity");
        requireNonBlank(name, "Name");
    }
    /**
     * Calculates the thermal diffusivity of the material as the ratio
     * of thermal conductivity to volumetric heat capacity.
     * @return the thermal diffusivity in m²/s
     */
    public double thermalDiffusivity() {
        return thermalConductivity/ volumetricHeatCapacity();
    }

    public double volumetricHeatCapacity() {
        return density * specificHeatCapacity;
    }
}

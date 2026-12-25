package com.calebjacobson.voxelphysics.thermal;

import com.calebjacobson.voxelphysics.materials.ThermalMaterial;

import static com.calebjacobson.voxelphysics.util.Preconditions.*;

/**
 * Represents the local thermal state of a homogeneous material.
 * Assumes spatially uniform temperature, constant material properties,
 * and no phase transitions. Physical volume is supplied externally.
 */
public class ThermalCell {
    private double temperature; // K
    private final ThermalMaterial material;

    /**
     * Constructs a homogenous thermal cell
     * @param temperature cell's temperature in Kelvin (K)
     * @param material cell's ThermalMaterial
     */
    public ThermalCell(double temperature, ThermalMaterial material) {
        this.temperature = requireNonNegativeFinite(temperature, "Temperature");
        this.material = requireNonNull(material, "Thermal Material");
    }

    /**
    * @return the cell's temperature in Kelvin (K)
     */
    public double getTemperature() {
        return temperature;
    }
    public ThermalMaterial getMaterial() {
        return material;
    }

    /**
     * @param volume the volume of the cell in cubic meters (m^3)
     * @return the cell's mass in kg
     */
    public double mass(double volume) {
        requirePositiveFinite(volume, "Volume");
        return requirePositiveFinite(material.density() * volume, "Mass");
    }
    /**
     * Calculates the cell's total heat capacity from its mass
     * and material's specific heat capacity.
     * @param volume the volume of the cell in cubic meters (m^3)
     * @return the total heat capacity in J/K
     */
    public double totalHeatCapacity(double volume) {
        return requirePositiveFinite(mass(volume) * material.specificHeatCapacity(), "Total Heat Capacity");
    }

    /**
     * Adds or removes thermal energy from this cell, updating its temperature.
     * @param energy thermal energy in joules; negative values remove energy
     * @param volume the volume of the cell in cubic meters (m^3)
     * @throws IllegalArgumentException if energy is non-finite or would
     *         result in a negative or non-finite temperature
     */
    public void addEnergy(double energy, double volume) {
        temperature = temperatureAfterEnergyChange(energy, volume);
    }

    public double temperatureAfterEnergyChange(double energy, double volume) {
        requireFinite(energy, "Energy");
        return requireNonNegativeFinite(temperature + energy / totalHeatCapacity(volume), "Temperature After Energy Change");
    }
}

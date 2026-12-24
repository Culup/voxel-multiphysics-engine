package com.calebjacobson.voxelphysics.thermal;

import com.calebjacobson.voxelphysics.materials.ThermalMaterial;

/**
 * Represents a homogeneous thermal cell with a spatially uniform temperature.
 * Assumes fixed volume, constant material properties,
 * and no phase transitions.
 */
public class ThermalCell {
    private final double volume; // m^3
    private double temperature; // K
    private final ThermalMaterial material;

    /**
     * Constructs a homogenous thermal cell
     * @param volume cell's volume in cubic meters (m^3)
     * @param temperature cell's temperature in Kelvin (K)
     * @param material cell's ThermalMaterial
     */
    public ThermalCell(double volume, double temperature, ThermalMaterial material) {
        if(!Double.isFinite(volume) || volume <= 0) {
            throw new IllegalArgumentException("Volume must be finite and positive");
        }
        if(!Double.isFinite(temperature) || temperature < 0) {
            throw new IllegalArgumentException("Temperature must be finite and non-negative");
        }
        if(material == null) {
            throw new IllegalArgumentException("Material must exist");
        }
        this.volume = volume;
        this.temperature = temperature;
        this.material = material;
    }

    /**
    * @return the cell's volume in cubic meters (m^3)
     */
    public double getVolume() {
        return volume;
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
     * @return the cell's mass in kg
     */
    public double mass() {
        return material.density() * volume;
    }
    /**
     * Calculates the cell's total heat capacity from its mass
     * and material's specific heat capacity.
     *
     * @return the total heat capacity in J/K
     */
    public double totalHeatCapacity() {
        return mass() * material.specificHeatCapacity();
    }

    /**
     * Adds or removes thermal energy from this cell, updating its temperature.
     *
     * @param energy thermal energy in joules; negative values remove energy
     * @throws IllegalArgumentException if energy is non-finite or would
     *         result in a negative or non-finite temperature
     */
    public void addEnergy(double energy) {
        if(!Double.isFinite(energy)) {
            throw new IllegalArgumentException("Energy must be finite");
        }
        double newTemp = temperature + energy/totalHeatCapacity();
        if(!Double.isFinite(newTemp) || newTemp < 0) {
            throw new IllegalArgumentException("Energy must result in a non-negative, finite temperature");
        }
        temperature = newTemp;
    }
}

package com.calebjacobson.voxelphysics.materials;

// Will be assuming material properties ~ constant for initial implementation
// density - kg/m^3, specific heat capacity - J/(kg*K), thermal conductivity - W/(m * K)
public record ThermalMaterial(String name, double density, double specificHeatCapacity, double thermalConductivity) {
    public ThermalMaterial {
        if(!Double.isFinite(density) || density <= 0) {
            throw new IllegalArgumentException("Density must be finite and positive");
        }
        if(!Double.isFinite(specificHeatCapacity) || specificHeatCapacity <= 0) {
            throw new IllegalArgumentException("Specific heat capacity must be finite and positive");
        }
        if(!Double.isFinite(thermalConductivity) || thermalConductivity < 0) {
            throw new IllegalArgumentException("Thermal conductivity must be finite and non-negative");
        }
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must be non-null and not blank");
        }
    }

    // thermal diffusivity ~ m^2/s
    public double thermalDiffusivity() {
        return thermalConductivity/(density * specificHeatCapacity);
    }
}

package com.calebjacobson.voxelphysics.thermal;

import static com.calebjacobson.voxelphysics.util.Preconditions.*;

/**
 * Provides utility methods for calculating conductive heat transfer
 * between thermal cells using Fourier's law.
 */
public final class ThermalConduction {
    private ThermalConduction() { }

    /**
     * Calculates the rate of conductive heat transfer between two thermal
     * cells using their thermal resistances in series.
     * Assumes one-dimensional conduction, perfect thermal contact,
     * uniform cell temperatures, and constant material properties.
     * Neither cell's temperature is modified.
     * @param cellA the first thermal cell
     * @param cellB the second thermal cell
     * @param contactArea the shared interface area in square meters (m²)
     * @param distanceA the distance from cell A's center to the interface in meters
     * @param distanceB the distance from cell B's center to the interface in meters
     * @return the heat transfer rate in watts (W), positive for transfer
     *         from A to B and negative for transfer from B to A;
     *         zero if either material is perfectly insulating, the
     *         temperatures are equal, or the contact area is zero
     * @throws IllegalArgumentException if either cell is null,
     *         the contact area is negative or non-finite,
     *         or either distance is non-positive or non-finite
     */
    public static double heatTransferRate(ThermalCell cellA, ThermalCell cellB, double contactArea, double distanceA, double distanceB) {
        double kA = cellA.getMaterial().thermalConductivity();
        double kB = cellB.getMaterial().thermalConductivity();
        if(kA == 0 || kB == 0) {
            return 0.0;
        }
        return thermalConductance(cellA, cellB, contactArea, distanceA, distanceB) * (cellA.getTemperature() - cellB.getTemperature());
    }

    public static double thermalConductance(ThermalCell cellA, ThermalCell cellB, double contactArea, double distanceA, double distanceB) {
        requireNonNull(cellA, "Cell A");
        requireNonNull(cellB, "Cell B");
        requireNonNegativeFinite(contactArea, "Contact Area");
        requirePositiveFinite(distanceA, "Distance A");
        requirePositiveFinite(distanceB, "Distance B");
        double kA = cellA.getMaterial().thermalConductivity();
        double kB = cellB.getMaterial().thermalConductivity();
        if(kA == 0 || kB == 0) {
            return 0.0;
        }
        return contactArea / (distanceA / kA + distanceB / kB);
    }
}

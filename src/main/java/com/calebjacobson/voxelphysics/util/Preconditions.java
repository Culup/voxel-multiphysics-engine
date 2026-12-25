package com.calebjacobson.voxelphysics.util;

/**
 * Provides utility methods for validating arguments and enforcing
 * preconditions throughout the physics engine.
 * All validation methods return the original value when valid
 * and throw an IllegalArgumentException otherwise.
 */
public final class Preconditions {
    private Preconditions() { }

    /**
     * Requires a value to be neither NaN nor infinite.
     *
     * @param value the value to validate
     * @param name the parameter name used in exception messages
     * @return the validated value
     * @throws IllegalArgumentException if the value is non-finite
     */
    public static double requireFinite(double value, String name) {
        if(!Double.isFinite(value)) {
            throw new IllegalArgumentException(name + " must be finite");
        }
        return value;
    }
    /**
     * Requires a value to be finite and strictly positive.
     *
     * @param value the value to validate
     * @param name the parameter name used in exception messages
     * @return the validated value
     * @throws IllegalArgumentException if the value is non-finite
     *         or less than or equal to zero
     */
    public static double requirePositiveFinite(double value, String name) {
        requireFinite(value, name);
        if(value <= 0) {
            throw new IllegalArgumentException(name + " must be strictly positive");
        }
        return value;
    }
    /**
     * Requires a value to be finite and non-negative.
     *
     * @param value the value to validate
     * @param name the parameter name used in exception messages
     * @return the validated value
     * @throws IllegalArgumentException if the value is negative
     *         or non-finite
     */
    public static double requireNonNegativeFinite(double value, String name) {
        requireFinite(value, name);
        if(value < 0) {
            throw new IllegalArgumentException(name + " must be non-negative");
        }
        return value;
    }
    /**
     * Requires an object reference to be non-null.
     *
     * @param <T> the type of the object
     * @param value the object to validate
     * @param name the parameter name used in exception messages
     * @return the validated object
     * @throws IllegalArgumentException if the object is null
     */
    public static <T> T requireNonNull(T value, String name) {
        if(value == null) {
            throw new IllegalArgumentException(name + " must not be null");
        }
        return value;
    }
    /**
     * Requires a string to be neither null, empty, nor whitespace-only.
     *
     * @param value the string to validate
     * @param name the parameter name used in exception messages
     * @return the validated string
     * @throws IllegalArgumentException if the string is null or blank
     */
    public static String requireNonBlank(String value, String name) {
        requireNonNull(value, name);
        if(value.isBlank()) {
            throw new IllegalArgumentException(name + " must not be blank");
        }
        return value;
    }
}

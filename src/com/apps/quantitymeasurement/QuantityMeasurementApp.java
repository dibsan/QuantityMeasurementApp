package com.apps.quantitymeasurement;

/**
 * QuantityMeasurementApp - UC1: Feet measurement equality
 * This class handles checking the equality of two numerical values measured in feet.
 */
public class QuantityMeasurementApp {

    // Inner class to represent Feet measurement (Encapsulated & Immutable)
    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        /**
         * Overrides equals() method to evaluate value-based equality.
         * Handles reference, null, type, and floating-point checks.
         */
        @Override
        public boolean equals(Object obj) {
            // 1. Reference Check: Points to the same memory slot?
            if (this == obj) return true;
            
            // 2. Null Check & 3. Type Check: Existential and exact type verification
            if (obj == null || getClass() != obj.getClass()) return false;
            
            // 4. Value Comparison: Double.compare eliminates floating-point precision issues
            Feet feet = (Feet) obj;
            return Double.compare(feet.value, value) == 0;
        }
    }

    // Main method to demonstrate manual verification
    public static void main(String[] args) {
        Feet feet1 = new Feet(1.0);
        Feet feet2 = new Feet(1.0);

        System.out.println("Input: 1.0 ft and 1.0 ft");
        System.out.println("Output: Equal (" + feet1.equals(feet2) + ")");
    }
}
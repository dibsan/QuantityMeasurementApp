package com.apps.quantitymeasurement;

public enum LengthUnit {

    FEET(1.0),
    INCH(1.0 / 12),
    YARDS(3.0),                 // 1 yard = 3 feet
    CENTIMETERS(0.0328084);     // 1 cm = 0.0328084 feet

    private final double toFeet;

    LengthUnit(double toFeet) {
        this.toFeet = toFeet;
    }

    public double toFeet(double value) {
        return value * toFeet;
    }
}
public enum VolumeUnit implements IMeasurable {

    LITRE(1.0),           // Base unit
    MILLILITRE(0.001),   // 1 mL = 0.001 L
    GALLON(3.78541);     // 1 gallon = 3.78541 L

    private final double conversionFactor;

    VolumeUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    // Return conversion factor
    @Override
    public double getConversionFactor() {
        return conversionFactor;
    }

    // Convert to base unit (LITRE)
    @Override
    public double convertToBaseUnit(double value) {
        return value * conversionFactor;
    }

    // Convert from base unit (LITRE)
    @Override
    public double convertFromBaseUnit(double baseValue) {
        return baseValue / conversionFactor;
    }

    // Unit name
    @Override
    public String getUnitName() {
        return this.name();
    }
}
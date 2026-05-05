public QuantityLength add(QuantityLength other) {
    if (other == null) {
        throw new IllegalArgumentException("Other quantity cannot be null");
    }

    if (this.unit == null || other.unit == null) {
        throw new IllegalArgumentException("Unit cannot be null");
    }

    if (!Double.isFinite(this.value) || !Double.isFinite(other.value)) {
        throw new IllegalArgumentException("Invalid numeric value");
    }

    // Convert both to feet
    double thisInFeet = this.toFeet();
    double otherInFeet = other.toFeet();

    // Add
    double sumInFeet = thisInFeet + otherInFeet;

    // Convert back to THIS unit
    double resultValue = sumInFeet / this.unit.toFeet(1);

    return new QuantityLength(resultValue, this.unit);
}
public class QuantityLength {

    private final double value;
    private final LengthUnit unit;

    public QuantityLength(double value, LengthUnit unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Invalid value");
        }

        this.value = value;
        this.unit = unit;
    }

    private double toFeet() {
        return unit.toFeet(value);
    }

    // =========================
    // UC6 (already exists)
    // =========================
    public QuantityLength add(QuantityLength other) {
        if (other == null) {
            throw new IllegalArgumentException("Other cannot be null");
        }

        double sumFeet = this.toFeet() + other.toFeet();
        double result = this.unit.fromFeet(sumFeet);

        return new QuantityLength(result, this.unit);
    }

    // =========================
    // 🔥 UC7 NEW METHOD
    // =========================
    public QuantityLength add(QuantityLength other, LengthUnit targetUnit) {

        if (other == null) {
            throw new IllegalArgumentException("Other cannot be null");
        }

        if (targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }

        if (!Double.isFinite(this.value) || !Double.isFinite(other.value)) {
            throw new IllegalArgumentException("Invalid numeric value");
        }

        // Convert both → feet
        double sumFeet = this.toFeet() + other.toFeet();

        // Convert → target unit
        double result = targetUnit.fromFeet(sumFeet);

        return new QuantityLength(result, targetUnit);
    }

    // =========================
    // equals()
    // =========================
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof QuantityLength)) return false;

        QuantityLength other = (QuantityLength) obj;

        return Math.abs(this.toFeet() - other.toFeet()) < 0.0001;
    }

    // =========================
    // toString()
    // =========================
    @Override
    public String toString() {
        return "Quantity(" + value + ", " + unit + ")";
    }
}
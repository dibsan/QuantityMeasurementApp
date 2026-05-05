public class QuantityMeasurementApp {

    public static void main(String[] args) {

        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(12.0, LengthUnit.INCHES);

        // UC6
        System.out.println("UC6: " + q1.add(q2));

        // UC7
        System.out.println("Feet: " + q1.add(q2, LengthUnit.FEET));
        System.out.println("Inches: " + q1.add(q2, LengthUnit.INCHES));
        System.out.println("Yards: " + q1.add(q2, LengthUnit.YARDS));
        System.out.println("CM: " + q1.add(q2, LengthUnit.CENTIMETERS));
    }
}
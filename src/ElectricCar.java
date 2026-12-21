/**
 * Bonus class showing multi-level inheritance: Vehicle -> Car -> ElectricCar.
 */
public class ElectricCar extends Car {
    private final double batteryKwh;

    /**
     * Creates an electric car. The fuel type is always "Electric".
     *
     * @param brand      manufacturer name
     * @param year       production year
     * @param doors      number of doors (1 - 6)
     * @param batteryKwh battery capacity in kWh (must be positive)
     * @throws IllegalArgumentException if any value is invalid
     */
    public ElectricCar(String brand, int year, int doors, double batteryKwh) {
        super(brand, year, doors, "Electric");
        if (Double.isNaN(batteryKwh) || batteryKwh <= 0) {
            throw new IllegalArgumentException("Battery capacity must be positive but was " + batteryKwh);
        }
        this.batteryKwh = batteryKwh;
    }

    /** @return the battery capacity in kWh */
    public double getBatteryKwh() {
        return batteryKwh;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " electric car: silent start, " + batteryKwh + " kWh battery ready.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " electric car: motor off and charging port unlocked.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery: " + batteryKwh + " kWh");
    }
}

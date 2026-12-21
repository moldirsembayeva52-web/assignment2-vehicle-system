/**
 * A car: a Vehicle with doors and a fuel type.
 */
public class Car extends Vehicle {
    private final int doors;
    private final String fuelType;

    /**
     * Creates a car and passes the shared data to the Vehicle constructor.
     *
     * @param brand    manufacturer name
     * @param year     production year
     * @param doors    number of doors (1 - 6)
     * @param fuelType fuel type, for example Petrol or Diesel
     * @throws IllegalArgumentException if any value is invalid
     */
    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        if (doors < 1 || doors > 6) {
            throw new IllegalArgumentException("Doors must be between 1 and 6 but was " + doors);
        }
        if (fuelType == null || fuelType.trim().isEmpty()) {
            throw new IllegalArgumentException("Fuel type must not be null or empty");
        }
        this.doors = doors;
        this.fuelType = fuelType.trim();
    }

    /** @return the number of doors */
    public int getDoors() {
        return doors;
    }

    /** @return the fuel type */
    public String getFuelType() {
        return fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " car: engine started with the key fob (fuel: " + fuelType + ").");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " car: engine stopped and doors locked.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Car | Doors: " + doors + " | Fuel: " + fuelType);
    }
}

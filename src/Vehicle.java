import java.time.Year;

/**
 * Abstract superclass of every vehicle in the Vehicle Management System.
 * It stores the data shared by all vehicles and forces every subclass to
 * provide its own engine behaviour (abstraction).
 */
public abstract class Vehicle {
    private static final int FIRST_VEHICLE_YEAR = 1886;

    /** Protected: visible to subclasses (and the same package), hidden from everyone else. */
    protected final String brand;
    protected final int year;

    /** Private: only Vehicle can touch the reference; others use the getter and setter. */
    private Driver driver;

    /**
     * Creates a vehicle and validates the shared data.
     *
     * @param brand manufacturer name (must not be null or blank)
     * @param year  production year (1886 up to next year)
     * @throws IllegalArgumentException if brand or year is invalid
     */
    public Vehicle(String brand, int year) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Brand must not be null or empty");
        }
        int latestYear = Year.now().getValue() + 1;
        if (year < FIRST_VEHICLE_YEAR || year > latestYear) {
            throw new IllegalArgumentException(
                    "Year must be between " + FIRST_VEHICLE_YEAR + " and " + latestYear + " but was " + year);
        }
        this.brand = brand.trim();
        this.year = year;
    }

    /** Starts the engine. Every concrete vehicle type implements this differently. */
    public abstract void startEngine();

    /** Stops the engine. Every concrete vehicle type implements this differently. */
    public abstract void stopEngine();

    /** Prints the brand and the year of the vehicle. */
    public void displayInfo() {
        System.out.println("Brand: " + brand + " | Year: " + year);
    }

    /** @return the driver of this vehicle, or null if none is assigned */
    public Driver getDriver() {
        return driver;
    }

    /**
     * Assigns a driver to this vehicle. The same Driver object may be given to
     * many vehicles. Passing null removes the driver.
     */
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    /** @return true if a driver is assigned */
    public boolean hasDriver() {
        return driver != null;
    }

    /**
     * Prints the driver information (package-private: default access).
     * Safe when no driver is assigned.
     */
    void displayDriver() {
        if (driver == null) {
            System.out.println("Driver: none assigned to this " + brand);
        } else {
            driver.displayDriverInfo();
        }
    }

    /** @return the manufacturer name */
    public String getBrand() {
        return brand;
    }

    /** @return the production year */
    public int getYear() {
        return year;
    }
}

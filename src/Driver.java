/**
 * A driver who can be associated with many vehicles.
 * The Driver object is created independently and only referenced by vehicles
 * (aggregation), so one driver can be shared by several vehicles.
 */
public class Driver {
    private final String name;
    private final String licenseNumber;

    /**
     * Creates a driver.
     *
     * @param name          full name (must not be null or blank)
     * @param licenseNumber driving licence number (must not be null or blank)
     * @throws IllegalArgumentException if a value is null or blank
     */
    public Driver(String name, String licenseNumber) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Driver name must not be null or empty");
        }
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("License number must not be null or empty");
        }
        this.name = name.trim();
        this.licenseNumber = licenseNumber.trim();
    }

    /** @return the driver's name */
    public String getName() {
        return name;
    }

    /** @return the driving licence number */
    public String getLicenseNumber() {
        return licenseNumber;
    }

    /** Prints the name and licence number of the driver. */
    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " | License: " + licenseNumber);
    }
}

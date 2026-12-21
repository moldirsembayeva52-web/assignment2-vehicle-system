/**
 * A motorcycle: a Vehicle that may have a sidecar.
 */
public class Motorcycle extends Vehicle {
    private final boolean hasSidecar;

    /**
     * Creates a motorcycle and passes the shared data to the Vehicle constructor.
     *
     * @param brand      manufacturer name
     * @param year       production year
     * @param hasSidecar true if a sidecar is attached
     * @throws IllegalArgumentException if brand or year is invalid
     */
    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    /** @return true if the motorcycle has a sidecar */
    public boolean hasSidecar() {
        return hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " motorcycle: engine started with the kick starter"
                + (hasSidecar ? " (sidecar attached)." : "."));
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " motorcycle: engine stopped and kickstand lowered.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Motorcycle | Sidecar: " + (hasSidecar ? "yes" : "no"));
    }
}

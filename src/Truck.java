/**
 * A truck: a Vehicle with a load capacity and a number of axles.
 */
public class Truck extends Vehicle {
    private final double capacity;
    private final int numAxles;

    /**
     * Creates a truck and passes the shared data to the Vehicle constructor.
     *
     * @param brand    manufacturer name
     * @param year     production year
     * @param capacity load capacity in tons (must be positive)
     * @param numAxles number of axles (at least 2)
     * @throws IllegalArgumentException if any value is invalid
     */
    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        if (Double.isNaN(capacity) || capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive but was " + capacity);
        }
        if (numAxles < 2) {
            throw new IllegalArgumentException("A truck needs at least 2 axles but had " + numAxles);
        }
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    /** @return the load capacity in tons */
    public double getCapacity() {
        return capacity;
    }

    /** @return the number of axles */
    public int getNumAxles() {
        return numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " truck: diesel engine started and air brakes released.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " truck: engine stopped and parking brake set.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Truck | Capacity: " + capacity + " t | Axles: " + numAxles);
    }
}

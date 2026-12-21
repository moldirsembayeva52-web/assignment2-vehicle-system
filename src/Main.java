import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * Driver program for the Vehicle Management System.
 * Demonstrates inheritance, abstraction, composition/aggregation and
 * polymorphism with an array of Vehicle objects.
 */
public class Main {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        // ----- Step 1: create the vehicles -----
        Car car = new Car("Toyota", 2021, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 18.5, 3);
        ElectricCar electricCar = new ElectricCar("Tesla", 2023, 4, 75.0);

        // ----- Step 2: create the drivers -----
        Driver aruzhan = new Driver("Aruzhan Bekova", "KZ-100245");
        Driver marat = new Driver("Marat Sadykov", "KZ-200871");

        // ----- Step 3: assign drivers to vehicles -----
        car.setDriver(aruzhan);
        motorcycle.setDriver(aruzhan); // one driver, several vehicles (aggregation)
        truck.setDriver(marat);
        // electricCar has no driver on purpose, to show safe null handling

        // ----- Step 4: store all vehicles in one array -----
        Vehicle[] vehicles = {car, motorcycle, truck, electricCar};

        // ----- Step 5: polymorphic loop -----
        System.out.println("=== Vehicle processing (" + vehicles.length + " vehicles) ===");
        for (Vehicle vehicle : vehicles) {
            System.out.println("--- " + vehicle.getBrand() + " ("
                    + vehicle.getClass().getSimpleName() + ") ---");
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            System.out.println();
        }

        // ----- Step 6: driver information for each vehicle -----
        System.out.println("=== Driver information ===");
        for (Vehicle vehicle : vehicles) {
            System.out.print(vehicle.getBrand() + " -> ");
            vehicle.displayDriver();
        }
        System.out.println();

        // ----- Testing requirements -----
        runTests(car, motorcycle, truck, electricCar, aruzhan, marat, vehicles);
    }

    /** Runs simple self-checks that cover the testing requirements. */
    private static void runTests(Car car, Motorcycle motorcycle, Truck truck, ElectricCar electricCar,
                                 Driver aruzhan, Driver marat, Vehicle[] vehicles) {
        System.out.println("=== Self-tests ===");

        // Each subclass independently + constructor chaining with super(...)
        check("Car passes brand/year to Vehicle via super()",
                car.getBrand().equals("Toyota") && car.getYear() == 2021
                        && car.getDoors() == 4 && car.getFuelType().equals("Petrol"));
        check("Motorcycle passes brand/year to Vehicle via super()",
                motorcycle.getBrand().equals("Yamaha") && motorcycle.getYear() == 2019
                        && !motorcycle.hasSidecar());
        check("Truck passes brand/year to Vehicle via super()",
                truck.getBrand().equals("Volvo") && truck.getYear() == 2018
                        && truck.getCapacity() == 18.5 && truck.getNumAxles() == 3);
        check("ElectricCar chains through Car to Vehicle (multi-level)",
                electricCar.getBrand().equals("Tesla") && electricCar.getFuelType().equals("Electric")
                        && electricCar instanceof Car && electricCar instanceof Vehicle);

        // Overridden methods behave correctly
        check("Car.startEngine() prints car-specific text",
                capture(car::startEngine).contains("Toyota car: engine started"));
        check("Motorcycle.startEngine() prints motorcycle-specific text",
                capture(motorcycle::startEngine).contains("Yamaha motorcycle: engine started"));
        check("Truck.stopEngine() prints truck-specific text",
                capture(truck::stopEngine).contains("Volvo truck: engine stopped"));
        check("ElectricCar overrides Car.startEngine()",
                capture(electricCar::startEngine).contains("electric car: silent start"));
        check("displayInfo() starts with brand and year from Vehicle",
                capture(car::displayInfo).startsWith("Brand: Toyota | Year: 2021"));

        // Driver - Vehicle relationships
        check("Driver is shared by two vehicles (aggregation)",
                car.getDriver() == aruzhan && motorcycle.getDriver() == aruzhan);
        check("Different vehicle can have a different driver", truck.getDriver() == marat);
        check("Vehicle without driver returns null and hasDriver() is false",
                electricCar.getDriver() == null && !electricCar.hasDriver());
        check("displayDriver() is safe when no driver is assigned",
                capture(electricCar::displayDriver).contains("none assigned"));

        // Array processing
        check("Array stores all four vehicles", vehicles.length == 4);
        check("Array holds four different runtime types", countDistinctTypes(vehicles) == 4);
        check("Loop-based calls completed without exceptions (tests reached)", true);

        // Invalid data is rejected
        check("Blank brand is rejected", throwsIllegalArgument(() -> new Car(" ", 2020, 4, "Petrol")));
        check("Impossible year is rejected", throwsIllegalArgument(() -> new Motorcycle("Honda", 1800, false)));
        check("Zero capacity is rejected", throwsIllegalArgument(() -> new Truck("MAN", 2020, 0, 2)));
        check("Blank driver name is rejected", throwsIllegalArgument(() -> new Driver("", "KZ-1")));

        System.out.println("Result: " + passed + " passed, " + failed + " failed");
    }

    /** Records and prints one test result. */
    private static void check(String description, boolean condition) {
        if (condition) {
            passed++;
        } else {
            failed++;
        }
        System.out.println((condition ? "[PASS] " : "[FAIL] ") + description);
    }

    /** Runs the action and returns everything it printed. */
    private static String capture(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        try {
            action.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString();
    }

    /** @return true if the action throws IllegalArgumentException */
    private static boolean throwsIllegalArgument(Runnable action) {
        try {
            action.run();
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    /** @return how many different classes appear in the array */
    private static int countDistinctTypes(Vehicle[] array) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            boolean seenBefore = false;
            for (int j = 0; j < i; j++) {
                if (array[j].getClass() == array[i].getClass()) {
                    seenBefore = true;
                    break;
                }
            }
            if (!seenBefore) {
                count++;
            }
        }
        return count;
    }
}

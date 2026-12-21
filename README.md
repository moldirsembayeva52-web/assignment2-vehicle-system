# Assignment 2: Vehicle Management System (Inheritance and Abstraction)

**Author:** Moldir Sembayeva (group BDA2602)
**Language:** Java

---

## A. Project Overview

### Purpose
The Vehicle Management System is a console application that models different kinds of vehicles and the drivers who use them. It shows how a class hierarchy can share common behavior in one place while every vehicle type keeps its own special behavior.

| Class | Role |
|-------|------|
| `Vehicle` | **Abstract** superclass. Stores `brand` and `year`, holds a `Driver`, declares the abstract methods `startEngine()` and `stopEngine()` and has the concrete method `displayInfo()`. |
| `Car` | Subclass of `Vehicle` with `doors` and `fuelType`. |
| `Motorcycle` | Subclass of `Vehicle` with `hasSidecar`. |
| `Truck` | Subclass of `Vehicle` with `capacity` and `numAxles`. |
| `ElectricCar` | **Bonus** subclass of `Car` (multi-level inheritance: `Vehicle` -> `Car` -> `ElectricCar`). |
| `Driver` | Stores `name` and `licenseNumber`; can be shared by many vehicles. |
| `Main` | Creates the objects, stores them in a `Vehicle[]` array, processes them in a loop and runs self-tests. |

### How the topics are used

- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle` (direct inheritance). `ElectricCar` extends `Car`, so it is an *indirect* subclass of `Vehicle` (multi-level inheritance). The shared fields and methods are written once in `Vehicle`.
- **Abstraction:** `Vehicle` is `abstract`, so it cannot be instantiated. The abstract methods `startEngine()` and `stopEngine()` force every concrete subclass to describe how its own engine works.
- **Constructor chaining:** every subclass constructor starts with `super(...)`, and `ElectricCar` chains through `Car` to `Vehicle`.
- **Method overriding and polymorphism:** subclasses override the engine methods (and `displayInfo()`, which first calls `super.displayInfo()`). In `Main`, one loop over a `Vehicle[]` array calls the correct version for every object.
- **Composition and aggregation:** every `Vehicle` holds a `Driver` field (a *has-a* relationship). The `Driver` objects are created separately and can be given to several vehicles, so one driver is shared by many vehicles (aggregation). A vehicle may also have no driver, which is handled safely.
- **Encapsulation:** all subclass fields are `private`; `brand` and `year` are `protected`; the driver reference is `private` and reached through a getter and a setter. Invalid data is rejected with `IllegalArgumentException`.

---

## B. Class Hierarchy

![UML class diagram](docs/uml-diagram.png)

### Superclass: `Vehicle` (abstract)

| Member | Description |
|--------|-------------|
| `protected final String brand`, `protected final int year` | Shared data, visible to subclasses |
| `private Driver driver` | The vehicle's driver, hidden behind a getter and setter |
| `Vehicle(String brand, int year)` | Constructor; validates and initializes the fields |
| `abstract void startEngine()` / `stopEngine()` | Must be implemented by every concrete subclass |
| `void displayInfo()` | Concrete method; prints the brand and the year |
| `getDriver()`, `setDriver(Driver)`, `hasDriver()` | Access to the associated driver (`null` is allowed) |
| `void displayDriver()` | Default-access method; prints the driver or a "none assigned" message |

### Subclasses

| Class | Extra fields | Constructor |
|-------|--------------|-------------|
| `Car` | `doors` (int), `fuelType` (String) | `Car(brand, year, doors, fuelType)` calls `super(brand, year)` |
| `Motorcycle` | `hasSidecar` (boolean) | `Motorcycle(brand, year, hasSidecar)` calls `super(brand, year)` |
| `Truck` | `capacity` (double), `numAxles` (int) | `Truck(brand, year, capacity, numAxles)` calls `super(brand, year)` |
| `ElectricCar` (bonus) | `batteryKwh` (double) | `ElectricCar(brand, year, doors, batteryKwh)` calls `super(brand, year, doors, "Electric")` |

### Overridden methods

| Method | `Car` | `Motorcycle` | `Truck` | `ElectricCar` |
|--------|-------|--------------|---------|---------------|
| `startEngine()` | Starts with the key fob and mentions the fuel type | Kick starter, mentions a sidecar if present | Diesel engine starts and air brakes are released | Silent start, shows battery size |
| `stopEngine()` | Engine stopped, doors locked | Engine stopped, kickstand lowered | Engine stopped, parking brake set | Motor off, charging port unlocked |
| `displayInfo()` | `super.displayInfo()` + doors and fuel | `super.displayInfo()` + sidecar | `super.displayInfo()` + capacity and axles | `super.displayInfo()` (from `Car`) + battery |

All overriding methods use the `@Override` annotation so the compiler checks the signature.

### Access modifiers used

| Modifier | Where | Why |
|----------|-------|-----|
| `private` | Subclass fields, `Vehicle.driver`, `Driver` fields | Data hiding; only the class itself changes its state |
| `protected` | `Vehicle.brand`, `Vehicle.year` | Subclasses print the brand in their engine messages without getters |
| default (no modifier) | `Vehicle.displayDriver()` | Visible only inside the package, so `Main` can use it but code outside the package cannot |
| `public` | Constructors, getters, setters, `startEngine()`, `stopEngine()`, `displayInfo()` | The public interface of each class |

---

## C. Instructions to Compile and Run

Requirements: JDK 11 or newer.

```bash
git clone <your-repository-url>
cd assignment2-vehicle-system/src

# compile
javac *.java

# run
java Main
```

Or, from the repository root:

```bash
javac -d out src/*.java
java -cp out Main
```

---

## D. Screenshots

**1. Loop over the `Vehicle[]` array: `startEngine()`, `displayInfo()`, `stopEngine()` for every vehicle**

![Vehicle loop](docs/screenshots/01-vehicle-loop.png)

**2. Driver information for each vehicle (one shared driver and one vehicle without a driver)**

![Driver information](docs/screenshots/02-driver-information.png)

**3. Self-tests: constructor chaining, overriding, driver relationships, array processing and validation**

![Self-tests](docs/screenshots/03-self-tests.png)

The full text output is saved in [`docs/screenshots/output.txt`](docs/screenshots/output.txt).

---

## Testing

The testing requirements are covered by self-tests in `Main`, which print `[PASS]` or `[FAIL]` for each check (20 checks, all passing).

| Requirement | What is checked |
|-------------|-----------------|
| Each subclass independently | `Car`, `Motorcycle`, `Truck` and `ElectricCar` store all their fields correctly |
| Overridden methods | The text printed by `startEngine()` and `stopEngine()` is specific to each subclass; `displayInfo()` starts with the brand and year from `Vehicle` |
| Constructor chaining with `super` | `getBrand()` and `getYear()` return the values passed to the subclass constructor |
| Driver - Vehicle relationships | `Car` and `Motorcycle` return the *same* `Driver` object; `Truck` has another driver; `ElectricCar` has none and `displayDriver()` does not fail |
| Array processing | The array holds four objects of four different runtime types; the loop runs without exceptions |
| Invalid data | A blank brand, an impossible year, zero capacity and a blank driver name throw `IllegalArgumentException` |

---

## E. Reflection

Inheritance made the design much simpler because the data and behavior that every vehicle shares (`brand`, `year`, `displayInfo()` and the driver link) are written only once in `Vehicle`. Car, motorcycle and truck only add what is special about them, and a new type such as `ElectricCar` needed just a few lines by extending `Car`. Method overriding let each subclass customize the same method name: when the loop calls `startEngine()` on a `Vehicle[]` array, Java automatically chooses the car, motorcycle, truck or electric car version, so `Main` does not need `if` statements to check the type.

The main challenge was choosing the right access level. Making `brand` and `year` `protected` is convenient for subclasses, but it also opens them to every class in the same package, so I made them `final` and validated them in the constructor. I also learned that a method with default access, such as `displayDriver()`, can only be used inside the package, which is a useful way to keep helper methods out of the public interface. Another challenge was null safety: a vehicle may have no driver, so the code checks for `null` before using the driver. Finally, I had to remember that every constructor must call `super(...)` first, otherwise the superclass fields are never initialized.

---

## Branch Strategy

| Branch | Purpose |
|--------|---------|
| `main` | Working release |
| `feature/vehicle` | `Vehicle` superclass and the subclasses |
| `feature/driver` | `Driver` class, composition and aggregation |
| `feature/main` | Main program, array processing and self-tests |
| `feature/docs` | README, UML diagram and screenshots |

Each feature branch was merged into `main` with a merge commit.

---

## Repository Structure

```
assignment2-vehicle-system/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── ElectricCar.java   (bonus)
│   ├── Driver.java
│   └── Main.java
├── docs/
│   ├── screenshots/
│   └── uml-diagram.png
├── README.md
└── .gitignore
```

# Assignment 2: Vehicle Management System

## A. Project Overview
A console-based Java application designed to manage different types of vehicles and their assigned drivers. The project demonstrates core Object-Oriented Programming (OOP) principles:
- **Abstraction:** Implemented via the `abstract` class `Vehicle`, which defines common properties and abstract methods (`startEngine()` and `stopEngine()`) without exposing implementation details.
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` extend `Vehicle`, reusing shared attributes (`brand`, `year`, `driver`) and behaviors while adding their own specific fields.
- **Composition & Aggregation:** Each `Vehicle` contains a reference to a `Driver` object. Additionally, a single `Driver` (`Aliya Nurpeisova`) is associated with multiple vehicles (`Car` and `Truck`), demonstrating aggregation.

## B. Class Hierarchy
- **`Vehicle` (`src/Vehicle.java` — Abstract Superclass):**
  - Holds `protected` fields `brand` (`String`), `year` (`int`), and `driver` (`Driver`).
  - Declares abstract methods `startEngine()` and `stopEngine()`, and provides a concrete method `displayInfo()` along with `getDriver()` and `setDriver()`.
- **`Car` (`src/Car.java` — Subclass):**
  - Adds `private` fields `doors` (`int`) and `fuelType` (`String`).
  - Calls `super(brand, year)` in its constructor and overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- **`Motorcycle` (`src/Motorcycle.java` — Subclass):**
  - Adds a `private` field `hasSidecar` (`boolean`).
  - Calls `super(brand, year)` and overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- **`Truck` (`src/Truck.java` — Subclass):**
  - Adds `private` fields `capacity` (`double`) and `numAxles` (`int`).
  - Calls `super(brand, year)` and overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- **`Driver` (`src/Driver.java`):**
  - Encapsulates `private` fields `name` and `licenseNumber` with getters and `displayDriverInfo()`.
- **`Main` (`src/Main.java`):**
  - Creates objects of `Car`, `Motorcycle`, `Truck`, and `Driver`, assigns drivers, stores vehicles in a `Vehicle[]` array, and loops through them to invoke methods safely with `null` checks.

### Access Modifiers Used
- `private` is used for subclass-specific fields (`doors`, `fuelType`, `hasSidecar`, `capacity`, `numAxles`) and `Driver` fields to enforce encapsulation.
- `protected` is used in `Vehicle` (`brand`, `year`, `driver`) so that subclasses can access them directly while keeping them hidden from unrelated classes in other packages.

## C. Instructions to Compile and Run
```bash
cd src
javac *.java
java Main
```
## D. Screenshots
![Program Output](docs/screenshots/Снимок экрана 2026-12-23 193955.png)

## E. Reflection
Using inheritance and an abstract superclass (Vehicle) significantly simplified the design by eliminating code duplication. Common fields (brand, year, driver) and methods (displayInfo()) were defined once in Vehicle, allowing Car, Motorcycle, and Truck to focus only on their unique attributes. Method overriding made it easy to customize startEngine() and stopEngine() behavior for each vehicle type while processing all objects uniformly through a single Vehicle[] array.

While working with access modifiers, the main consideration was choosing between private, protected, and default (package-private) visibility. Using protected in Vehicle allowed subclasses to access fields like brand directly without extra getter calls, whereas keeping subclass-specific fields private ensured proper encapsulation. Combining inheritance with composition (Driver inside Vehicle) also highlighted the importance of checking for null references before calling methods on associated objects.
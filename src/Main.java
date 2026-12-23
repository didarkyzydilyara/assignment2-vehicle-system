public class Main {
    public static void main(String[] args) {

        Car car = new Car("Toyota Camry", 2023, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2022, false);
        Truck truck = new Truck("Porshe 991", 2021, 20.5, 4);

        Driver driver1 = new Driver("Min Yoongi", "KZ-102938");
        Driver driver2 = new Driver("Jeon Jungkook", "KZ-485721");

        car.setDriver(driver1);
        truck.setDriver(driver1);
        motorcycle.setDriver(driver2);

        Vehicle[] vehicles = {car, motorcycle, truck};

        System.out.println("=== Vehicle Management System ===");
        for (int i = 0; i < vehicles.length; i++) {
            Vehicle v = vehicles[i];
            if (v != null) {
                System.out.println("\n--- Vehicle #" + (i + 1) + " ---");
                v.startEngine();
                v.displayInfo();
                v.stopEngine();

                if (v.getDriver() != null) {
                    v.getDriver().displayDriverInfo();
                } else {
                    System.out.println("Driver: Not assigned");
                }
            }
        }
    }
}
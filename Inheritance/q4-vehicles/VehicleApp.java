public class VehicleApp {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle bicycle = new Bicycle("Mountain Bike", 21, 35.5);

        System.out.println("=== Car (Default Constructor) ===");
        car.displayVehicleDetails();
        System.out.println("Speed scaled by 1.5: " + car.calculateSpeed(1.5));

        System.out.println();

        System.out.println("=== Bicycle (Parameterized Constructor) ===");
        bicycle.displayVehicleDetails();
        System.out.println("Speed scaled by 1.5: " + bicycle.calculateSpeed(1.5));
    }
}

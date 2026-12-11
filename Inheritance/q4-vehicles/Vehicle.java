public class Vehicle {
    protected String vehicleName;

    public Vehicle() {
        this.vehicleName = "Unknown";
    }

    public Vehicle(String vehicleName) {
        this.vehicleName = vehicleName;
    }

    public void displayVehicleDetails() {
        System.out.println("Vehicle: " + vehicleName);
    }

    public double calculateSpeed() {
        return 0.0;
    }

    public double calculateSpeed(double factor) {
        return calculateSpeed() * factor;
    }
}

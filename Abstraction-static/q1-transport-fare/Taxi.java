public class Taxi extends Transport {

    public Taxi(String vehicleNumber, double distanceTravelled) {
        super(vehicleNumber, distanceTravelled);
    }

    @Override
    public double calculateFare() {
        return 20 * distanceTravelled + 50; // 50 is the base fee
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Fare: " + calculateFare());
    }
}

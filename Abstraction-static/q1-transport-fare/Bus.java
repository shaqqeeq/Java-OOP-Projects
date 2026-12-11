public class Bus extends Transport {

    public Bus(String vehicleNumber, double distanceTravelled) {
        super(vehicleNumber, distanceTravelled);
    }

    @Override
    public double calculateFare() {
        return 10 * distanceTravelled;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Fare: " + calculateFare());
    }
}

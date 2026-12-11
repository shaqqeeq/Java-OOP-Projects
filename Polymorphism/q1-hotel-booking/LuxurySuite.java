public class LuxurySuite extends Room {
    private boolean extraServicesIncluded;

    public LuxurySuite() {
        super();
        this.extraServicesIncluded = false;
    }

    public LuxurySuite(String roomNumber, String guestName, int nights, boolean extraServicesIncluded) {
        super(roomNumber, guestName, nights);
        this.extraServicesIncluded = extraServicesIncluded;
    }

    @Override
    public double calculateRoomCost() {
        double total = 200.0 * nights;
        if (extraServicesIncluded) {
            total += 75;
        }
        return total;
    }

    @Override
    public void displayRoomDetails() {
        super.displayRoomDetails();
        System.out.println("Breakfast & Airport Pickup: " + (extraServicesIncluded ? "Included" : "Not included"));
        System.out.println("Total Cost: $" + calculateRoomCost());
    }
}

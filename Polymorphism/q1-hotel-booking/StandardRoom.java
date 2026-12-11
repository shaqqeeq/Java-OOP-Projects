public class StandardRoom extends Room {
    private boolean wifiIncluded;

    public StandardRoom() {
        super();
        this.wifiIncluded = false;
    }

    public StandardRoom(String roomNumber, String guestName, int nights, boolean wifiIncluded) {
        super(roomNumber, guestName, nights);
        this.wifiIncluded = wifiIncluded;
    }

    @Override
    public double calculateRoomCost() {
        return 100.0 * nights;
    }

    @Override
    public void displayRoomDetails() {
        super.displayRoomDetails();
        System.out.println("Wi-Fi Included: " + (wifiIncluded ? "Yes" : "No"));
        System.out.println("Total Cost: $" + calculateRoomCost());
    }
}

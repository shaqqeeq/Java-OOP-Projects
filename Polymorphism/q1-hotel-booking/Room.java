public class Room {
    protected String roomNumber;
    protected String guestName;
    protected int nights;

    public Room() {
        this.roomNumber = "000";
        this.guestName = "Unknown";
        this.nights = 0;
    }

    public Room(String roomNumber, String guestName, int nights) {
        this.roomNumber = roomNumber;
        this.guestName = guestName;
        this.nights = nights;
    }

    public void displayRoomDetails() {
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Guest Name: " + guestName);
        System.out.println("Nights: " + nights);
    }

    // default rate of $150 per night
    public double calculateRoomCost() {
        return 150.0 * nights;
    }

    public double calculateRoomCost(int discountPerNight) {
        return calculateRoomCost() - (discountPerNight * nights);
    }
}

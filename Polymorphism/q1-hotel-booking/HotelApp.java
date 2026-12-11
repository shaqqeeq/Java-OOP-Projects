public class HotelApp {
    public static void main(String[] args) {
        Room standard = new StandardRoom();
        Room suite = new LuxurySuite("305", "Alice Green", 3, true);

        System.out.println("--- Standard Room ---");
        standard.displayRoomDetails();
        System.out.println("Discounted Cost (per night $10 off): $" + standard.calculateRoomCost(10));

        System.out.println();

        System.out.println("--- Luxury Suite ---");
        suite.displayRoomDetails();
        System.out.println("Discounted Cost (per night $15 off): $" + suite.calculateRoomCost(15));
    }
}

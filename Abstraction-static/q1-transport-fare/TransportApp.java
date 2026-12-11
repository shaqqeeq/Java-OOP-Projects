public class TransportApp {
    public static void main(String[] args) {
        Transport bus = new Bus("NB-4521", 12.5);
        Transport taxi = new Taxi("CAB-7788", 8);

        System.out.println("--- Bus ---");
        bus.displayDetails();
        System.out.println();
        System.out.println("--- Taxi ---");
        taxi.displayDetails();
    }
}

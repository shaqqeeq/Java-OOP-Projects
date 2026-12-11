public class DriverApp {
    public static void main(String[] args) {
        Driver driver1 = new Driver("D1001", "John Smith", 4000, 5);
        Driver driver2 = new Driver("D1002", "Emily Davis", 3500, 3);
        Driver driver3 = new Driver("D1003", "Michael Johnson", 5000);

        driver1.displayDriverDetails();
        driver2.displayDriverDetails();
        driver3.displayDriverDetails();

        System.out.println("Bonus for driver3 with custom rating 4: " + driver3.calculateBonus(4));

        // shortest constructor: score defaults to 1
        Driver newDriver = new Driver("D1004", "Nimal Perera");
        newDriver.setPerformanceScore(9); // invalid, falls back to 1
        System.out.println("New driver score after invalid input: " + newDriver.getPerformanceScore());
    }
}

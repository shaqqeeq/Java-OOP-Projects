public class ShopApp {
    public static void main(String[] args) {
        Product laptop = new Product("P1001", "Laptop", 1000.0, "Premium Member");

        Product phone = new Product("P1002", "Smartphone", 600.0);
        phone.setMembershipType("Regular Member");

        Product headphones = new Product("P1003", "Headphones");
        headphones.setBasePrice(200.0);

        laptop.displayProductDetails();
        phone.displayProductDetails();
        headphones.displayProductDetails();

        System.out.println("Estimated price for Smartphone with extra $5 seasonal discount: $"
                + phone.calculateFinalPrice(5));
    }
}

public class Product {
    private String productID;
    private String productName;
    private double basePrice;
    private String membershipType;

    public Product(String productID, String productName) {
        this(productID, productName, 0.0, "Non-Member");
    }

    public Product(String productID, String productName, double basePrice) {
        this(productID, productName, basePrice, "Non-Member");
    }

    public Product(String productID, String productName, double basePrice, String membershipType) {
        this.productID = productID;
        this.productName = productName;
        this.basePrice = basePrice;
        setMembershipType(membershipType);
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public String getMembershipType() {
        return membershipType;
    }

    // anything that isn't a valid type falls back to Non-Member
    public void setMembershipType(String membershipType) {
        if ("Premium Member".equals(membershipType) || "Regular Member".equals(membershipType)
                || "Non-Member".equals(membershipType)) {
            this.membershipType = membershipType;
        } else {
            this.membershipType = "Non-Member";
        }
    }

    private double getDiscountRate() {
        if (membershipType.equals("Premium Member")) {
            return 0.20;
        } else if (membershipType.equals("Regular Member")) {
            return 0.10;
        }
        return 0.0;
    }

    public double calculateFinalPrice() {
        return basePrice - (basePrice * getDiscountRate());
    }

    // extra seasonal discount is a flat amount, the stored values stay untouched
    public double calculateFinalPrice(double seasonalDiscount) {
        return calculateFinalPrice() - seasonalDiscount;
    }

    public void displayProductDetails() {
        System.out.println("Product ID: " + productID);
        System.out.println("Name: " + productName);
        System.out.println("Base Price: $" + basePrice);
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Final Price (after discount): $" + calculateFinalPrice());
        System.out.println();
    }
}

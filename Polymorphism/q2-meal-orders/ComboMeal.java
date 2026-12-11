public class ComboMeal extends Meal {
    private boolean includesDrinkAndDessert;

    public ComboMeal() {
        super();
        this.includesDrinkAndDessert = false;
    }

    public ComboMeal(String orderID, String customerName, int quantity, boolean includesDrinkAndDessert) {
        super(orderID, customerName, quantity);
        this.includesDrinkAndDessert = includesDrinkAndDessert;
    }

    @Override
    public double calculateBill() {
        double bill = 15.00 * quantity;
        if (includesDrinkAndDessert) {
            bill += 5;
        }
        return bill;
    }

    @Override
    public void displayOrderDetails() {
        super.displayOrderDetails();
        System.out.println("Includes Drink & Dessert: " + (includesDrinkAndDessert ? "Yes" : "No"));
        System.out.println("Total Bill: $" + calculateBill());
    }
}

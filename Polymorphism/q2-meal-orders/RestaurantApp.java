public class RestaurantApp {
    public static void main(String[] args) {
        Meal regular = new RegularMeal();
        Meal combo = new ComboMeal("C102", "Alice Green", 2, true);

        System.out.println("--- Regular Meal ---");
        regular.displayOrderDetails();
        System.out.println("Bill with $2 coupon: $" + regular.calculateBill(2));

        System.out.println();

        System.out.println("--- Combo Meal ---");
        combo.displayOrderDetails();
        System.out.println("Bill with $3 coupon: $" + combo.calculateBill(3));
    }
}

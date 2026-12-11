import java.util.Scanner;

public class ProductApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product product = new Product();

        System.out.print("Enter product ID: ");
        product.setProductId(Integer.parseInt(sc.nextLine()));
        System.out.print("Enter product name: ");
        product.setProductName(sc.nextLine());
        System.out.print("Enter price: ");
        product.setPrice(Double.parseDouble(sc.nextLine()));
        System.out.print("Enter quantity: ");
        product.setQuantity(Integer.parseInt(sc.nextLine()));

        System.out.println();
        product.displayDetails();
        System.out.println("Total stock value: " + product.calculateTotalValue());
        sc.close();
    }
}

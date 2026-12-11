public class ShapeApp {
    public static void main(String[] args) {
        Shape rectangle = new Rectangle();
        Shape triangle = new Triangle("Triangle", 6, 4);

        System.out.println("=== Rectangle (Default Constructor) ===");
        rectangle.displayShapeDetails();
        System.out.println("Area scaled by 2: " + rectangle.calculateArea(2));

        System.out.println();

        System.out.println("=== Triangle (Parameterized Constructor) ===");
        triangle.displayShapeDetails();
        System.out.println("Area scaled by 2: " + triangle.calculateArea(2));
    }
}

import java.util.Scanner;

public class EmployeeApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Basic Salary: ");
        double salary = Double.parseDouble(sc.nextLine());
        System.out.print("Enter Performance Rating (1-5): ");
        int rating = Integer.parseInt(sc.nextLine());

        Employee emp = new Employee(id, name, salary, rating);
        System.out.println();
        emp.displayEmployeeDetails();
        sc.close();
    }
}

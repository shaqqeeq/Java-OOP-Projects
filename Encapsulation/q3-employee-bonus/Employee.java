public class Employee {
    private int employeeId;
    private String name;
    private double basicSalary;
    private int performanceRating;

    public Employee(int employeeId, String name, double basicSalary, int performanceRating) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
        setPerformanceRating(performanceRating);
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public int getPerformanceRating() {
        return performanceRating;
    }

    public void setPerformanceRating(int rating) {
        if (rating >= 1 && rating <= 5) {
            this.performanceRating = rating;
        } else {
            System.out.println("Rating must be between 1 and 5, using 1 instead.");
            this.performanceRating = 1;
        }
    }

    public double calculateBonus() {
        double percentage;
        switch (performanceRating) {
            case 5:
                percentage = 0.20;
                break;
            case 4:
                percentage = 0.15;
                break;
            case 3:
                percentage = 0.10;
                break;
            case 2:
                percentage = 0.05;
                break;
            default:
                percentage = 0;
        }
        return basicSalary * percentage;
    }

    public double calculateTotalSalary() {
        return basicSalary + calculateBonus();
    }

    public void displayEmployeeDetails() {
        System.out.println("Employee Details:");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Performance Rating: " + performanceRating);
        System.out.println("Bonus: " + calculateBonus());
        System.out.println("Total Salary: " + calculateTotalSalary());
    }
}

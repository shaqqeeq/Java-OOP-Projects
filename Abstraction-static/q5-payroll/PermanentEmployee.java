public class PermanentEmployee extends Employee implements Payable {
    private double monthlySalary;

    public PermanentEmployee(int empId, String name, double monthlySalary) {
        super(empId, name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }

    @Override
    public void generatePayslip() {
        System.out.println("Payslip - Permanent Employee");
        System.out.println("ID: " + empId + ", Name: " + name);
        System.out.println("Monthly salary: " + calculateSalary());
    }
}

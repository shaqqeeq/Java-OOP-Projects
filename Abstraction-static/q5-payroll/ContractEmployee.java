public class ContractEmployee extends Employee implements Payable {
    private double hourlyRate;
    private int hoursWorked;

    public ContractEmployee(int empId, String name, double hourlyRate, int hoursWorked) {
        super(empId, name);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public void generatePayslip() {
        System.out.println("Payslip - Contract Employee");
        System.out.println("ID: " + empId + ", Name: " + name);
        System.out.println(hoursWorked + " hours at " + hourlyRate + " per hour");
        System.out.println("Total pay: " + calculateSalary());
    }
}

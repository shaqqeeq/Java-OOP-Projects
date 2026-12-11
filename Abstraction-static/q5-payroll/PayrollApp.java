public class PayrollApp {
    public static void main(String[] args) {
        PermanentEmployee permanent = new PermanentEmployee(1, "Saman Fernando", 85000);
        ContractEmployee contract = new ContractEmployee(2, "Dilani Jayasinghe", 1200, 90);

        System.out.println("Permanent salary: " + permanent.calculateSalary());
        permanent.generatePayslip();

        System.out.println();

        System.out.println("Contract salary: " + contract.calculateSalary());
        contract.generatePayslip();
    }
}

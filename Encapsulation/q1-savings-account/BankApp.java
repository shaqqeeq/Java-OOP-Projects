import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        String number = sc.nextLine();
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        SavingsAccount account = new SavingsAccount(number, name);

        System.out.print("Enter Initial Deposit: ");
        account.deposit(Double.parseDouble(sc.nextLine()));

        System.out.print("Enter Deposit Amount: ");
        account.deposit(Double.parseDouble(sc.nextLine()));

        System.out.print("Enter Withdrawal Amount: ");
        account.withdraw(Double.parseDouble(sc.nextLine()));

        System.out.println();
        System.out.println("Final Account Details:");
        account.displayAccountDetails();
        sc.close();
    }
}

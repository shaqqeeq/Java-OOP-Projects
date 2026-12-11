public class MembershipApp {
    public static void main(String[] args) {
        Membership basic = new BasicMembership();
        Membership premium = new PremiumMembership("PM501", "Kamal Silva", 12, true);

        System.out.println("=== Basic Membership (Default Constructor) ===");
        basic.displayMembershipDetails();
        System.out.println("Base Fee: $" + basic.calculateFee());
        System.out.println("Fee with 10% discount: $" + basic.calculateFee(10));

        System.out.println();

        System.out.println("=== Premium Membership (Parameterized Constructor) ===");
        premium.displayMembershipDetails();
        System.out.println("Base Fee: $" + premium.calculateFee());
        System.out.println("Fee with 15% discount: $" + premium.calculateFee(15));
    }
}

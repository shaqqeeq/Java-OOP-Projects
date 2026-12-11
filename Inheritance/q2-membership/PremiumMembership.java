public class PremiumMembership extends Membership {
    private boolean includePersonalTraining;

    public PremiumMembership() {
        super();
        this.includePersonalTraining = false;
    }

    public PremiumMembership(String membershipID, String memberName, int durationMonths,
                             boolean includePersonalTraining) {
        super(membershipID, memberName, durationMonths);
        this.includePersonalTraining = includePersonalTraining;
    }

    @Override
    public double calculateFee() {
        double fee = 300 * durationMonths;
        if (includePersonalTraining) {
            fee += 100;
        }
        return fee;
    }

    @Override
    public void displayMembershipDetails() {
        super.displayMembershipDetails();
        System.out.println("Personal Training: " + includePersonalTraining);
        System.out.println("Total Fee: $" + calculateFee());
    }
}

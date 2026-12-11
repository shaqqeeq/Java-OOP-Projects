public class Membership {
    protected String membershipID;
    protected String memberName;
    protected int durationMonths;

    public Membership() {
        this.membershipID = "N/A";
        this.memberName = "N/A";
        this.durationMonths = 0;
    }

    public Membership(String membershipID, String memberName, int durationMonths) {
        this.membershipID = membershipID;
        this.memberName = memberName;
        this.durationMonths = durationMonths;
    }

    public void displayMembershipDetails() {
        System.out.println("Membership ID: " + membershipID);
        System.out.println("Member Name: " + memberName);
        System.out.println("Duration: " + durationMonths + " months");
    }

    public double calculateFee() {
        return 5000.00;
    }

    public double calculateFee(double discountPercentage) {
        double fee = calculateFee();
        return fee - (fee * discountPercentage / 100);
    }
}

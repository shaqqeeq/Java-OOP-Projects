public class PremiumCourse extends Course {
    private boolean includeCertification;

    public PremiumCourse() {
        super();
        this.includeCertification = false;
    }

    public PremiumCourse(String courseID, String courseName, int durationWeeks, boolean includeCertification) {
        super(courseID, courseName, durationWeeks);
        this.includeCertification = includeCertification;
    }

    @Override
    public double calculateTotalFee() {
        double fee = 150 * durationWeeks;
        if (includeCertification) {
            fee += 50;
        }
        return fee;
    }

    @Override
    public void displayCourseDetails() {
        super.displayCourseDetails();
        System.out.println("Certification Included: " + includeCertification);
        System.out.println("Total Fee: $" + calculateTotalFee());
    }
}

public class Student {
    private String studentID;
    private String studentName;
    private Course[] courses = new Course[3];
    private int courseCount = 0;

    public Student() {
        this.studentID = "N/A";
        this.studentName = "Unknown";
    }

    public Student(String studentID, String studentName) {
        this.studentID = studentID;
        this.studentName = studentName;
    }

    public void enrollCourse(Course course) {
        if (courseCount < courses.length) {
            courses[courseCount] = course;
            courseCount++;
        } else {
            System.out.println("Cannot enroll in more than " + courses.length + " courses.");
        }
    }

    public void displayStudentDetails() {
        System.out.println("Student ID: " + studentID);
        System.out.println("Name: " + studentName);
        System.out.println("Enrolled courses:");
        for (int i = 0; i < courseCount; i++) {
            courses[i].displayCourseDetails();
        }
    }
}

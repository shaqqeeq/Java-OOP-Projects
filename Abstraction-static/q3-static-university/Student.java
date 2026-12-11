public class Student {
    private static String universityName = "Not set";

    private String studentId;
    private String studentName;

    public Student() {
        this.studentId = "N/A";
        this.studentName = "Unknown";
    }

    public Student(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
    }

    public static void setUniversityName(String name) {
        universityName = name;
    }

    public void displayStudentInfo() {
        System.out.println(studentId + " | " + studentName + " | " + universityName);
    }
}

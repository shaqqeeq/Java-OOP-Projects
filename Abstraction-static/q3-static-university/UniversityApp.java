public class UniversityApp {
    public static void main(String[] args) {
        Student.setUniversityName("SLIIT");

        Student s1 = new Student("IT25001", "Amal");
        Student s2 = new Student("IT25002", "Bimali");
        Student s3 = new Student("IT25003", "Chamara");

        s1.displayStudentInfo();
        s2.displayStudentInfo();
        s3.displayStudentInfo();

        System.out.println();
        System.out.println("Changing the university name...");
        Student.setUniversityName("Sri Lanka Institute of Information Technology");

        s1.displayStudentInfo();
        s2.displayStudentInfo();
        s3.displayStudentInfo();
    }
}

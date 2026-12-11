public class StudentCourseApp {
    public static void main(String[] args) {
        Course c1 = new Course("SE1020", "Object Oriented Programming");
        Course c2 = new Course("SE1010", "Introduction to Programming");
        Course c3 = new Course("IT1030", "Mathematics for Computing");

        Student student = new Student("IT25000001", "Nimal Perera");
        student.enrollCourse(c1);
        student.enrollCourse(c2);
        student.enrollCourse(c3);

        student.displayStudentDetails();
    }
}

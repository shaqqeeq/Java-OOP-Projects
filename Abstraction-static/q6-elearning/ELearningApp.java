public class ELearningApp {
    public static void main(String[] args) {
        Student student = new Student("Kasun");
        student.enrollCourse("Java Fundamentals");

        Instructor instructor = new Instructor("Dr. Perera");
        instructor.enrollCourse("Advanced Databases");
        instructor.assignCourse("Java Fundamentals");
    }
}

public class Student implements Enrollable {
    private String name;

    public Student(String name) {
        this.name = name;
    }

    @Override
    public void enrollCourse(String courseName) {
        System.out.println(name + " (student) enrolled in " + courseName);
    }
}

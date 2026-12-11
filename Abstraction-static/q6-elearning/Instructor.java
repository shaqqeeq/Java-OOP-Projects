public class Instructor implements Enrollable, Teachable {
    private String name;

    public Instructor(String name) {
        this.name = name;
    }

    @Override
    public void enrollCourse(String courseName) {
        System.out.println(name + " (instructor) enrolled in " + courseName);
    }

    @Override
    public void assignCourse(String courseName) {
        System.out.println(name + " (instructor) assigned to teach " + courseName);
    }
}

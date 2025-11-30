public class Teacher extends FullTimeInstructor implements TeacherRole {


    public Teacher(String firstName, String lastName) {
        super(firstName, lastName);
        this.salaryRate = 7000;
    }

    public void teach(String subject) {
        System.out.println("Teaching " + subject);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}

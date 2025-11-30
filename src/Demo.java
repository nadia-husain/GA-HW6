public class Demo {
    public static void main(String[] args) {
        FullTimeInstructor fti1 = new FullTimeInstructor("Saad", "Iqbal");
        Teacher teacher1 = new Teacher("Maryam", "Ali");
        Student student1 = new Student("Nadia", "Husain", "Female");
        ClassRoom classRoom1 = new ClassRoom("Java Developer Bootcamp", teacher1);
        School school1 = new School("General Assembly");

        System.out.println(student1 + " is a student in " + school1 + "in the class of " + classRoom1
        + "which is being taught by " + fti1 + " alongside " + teacher1);
    }
}

public class Student extends Person implements StudentRole {

    public double currentGrade;
    public String gender;

    // not sure if i had to create two constructors but i did lol
    public Student(String firstName, String lastName, String gender) {
        super(firstName, lastName);
        this.gender = gender;
    }

    public Student(String firstName, String lastName, String gender, double currentGrade) {
        this(firstName, lastName, gender);
        this.currentGrade = currentGrade;

    }

    @Override
    public String toString() {
        return super.toString();
    }

    // not sure what this is supposed to do so ill just print stuff
    public void learn() {
        System.out.println(this.firstName + " has a grade of " + this.currentGrade);
    }
}

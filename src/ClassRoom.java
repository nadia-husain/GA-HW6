import java.util.List;

public class ClassRoom {
    public String className;
    public List<Student> studentList;
    public Teacher teacher;

    public ClassRoom(String className, Teacher teacher) {
        this.className = className;
        this.teacher = teacher;
    }

    public List<Student> getStudentList() {
        return studentList;
    }

    public String toString() {
        return studentList.toString();
    }
}

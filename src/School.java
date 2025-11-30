import java.util.ArrayList;
import java.util.List;

public class School {
    public String campusName;
    public List<ClassRoom> ClassRoomList;

    public School(String campusName) {
        this.campusName = campusName;
        this.ClassRoomList = new ArrayList<>();
    }
}

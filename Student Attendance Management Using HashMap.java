
import java.util.HashMap;
import java.util.Map;

public class AttendanceManagement {
    public static void main(String[] args) {
        HashMap<String, Integer> attendance = new HashMap<>();

        attendance.put("Imam", 95);
        attendance.put("Arun", 88);
        attendance.put("Rahul", 76);

        System.out.println("Student Attendance:");

        for (Map.Entry<String, Integer> entry : attendance.entrySet()) {
            System.out.println(entry.getKey() + " : "
                    + entry.getValue() + "%");
        }

        System.out.println("Imam's Attendance: "
                + attendance.get("Imam") + "%");
    }
}


import java.util.EnumMap;

enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY
}

public class EnumMapDemo {
    public static void main(String[] args) {
        EnumMap<Day, String> activities =
            new EnumMap<>(Day.class);

        activities.put(Day.MONDAY, "Java");
        activities.put(Day.TUESDAY, "Python");
        activities.put(Day.WEDNESDAY, "Data Structures");
        activities.put(Day.THURSDAY, "Database");
        activities.put(Day.FRIDAY, "AI");

        for (Day d : activities.keySet()) {
            System.out.println(d + " : " + activities.get(d));
        }
    }
}

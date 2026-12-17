
import java.util.*;

public class PropertiesDemo {
    public static void main(String[] args) {

        Properties p = new Properties();

        p.setProperty("appName", "Student Management");
        p.setProperty("version", "1.0");
        p.setProperty("developer", "CSE Department");

        System.out.println("Application Details:");

        System.out.println("Name: " +
                p.getProperty("appName"));

        System.out.println("Version: " +
                p.getProperty("version"));

        System.out.println("Developer: " +
                p.getProperty("developer"));
    }
}

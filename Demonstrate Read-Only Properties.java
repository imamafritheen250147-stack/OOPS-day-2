
import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Properties p = new Properties();

        try (FileInputStream fis =
                new FileInputStream("college.properties")) {

            p.load(fis);

            System.out.println(
                "College: " + p.getProperty("college")
            );

            System.out.println(
                "Department: " + p.getProperty("department")
            );

        } catch (IOException e) {
            System.out.println("Configuration File Error");
        }
    }
}

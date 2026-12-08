
import java.io.*;

public class StudentFile {
    public static void main(String[] args) {

        try {
            FileWriter fw = new FileWriter("student.txt");

            fw.write("Name: Imam\n");
            fw.write("Department: CSE\n");
            fw.write("Year: Second Year\n");

            fw.close();

            BufferedReader br = new BufferedReader(
                    new FileReader("student.txt"));

            String line;

            System.out.println("Student Details:");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

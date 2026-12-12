import java.io.*;

public class AppendFile {
    public static void main(String[] args) {

        try {
            FileWriter fw = new FileWriter("students.txt", true);

            fw.write("Student: Imam\n");
            fw.write("Department: CSE\n");

            fw.close();

            BufferedReader br = new BufferedReader(
                    new FileReader("students.txt"));

            String line;

            System.out.println("File Contents:");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

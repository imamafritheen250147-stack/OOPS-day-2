
import java.io.*;

public class Main {
    public static void main(String[] args) {
        try {
            BufferedWriter bw =
                new BufferedWriter(
                    new FileWriter("student.txt")
                );

            bw.write("Name: Imam");
            bw.newLine();

            bw.write("Department: CSE");
            bw.newLine();

            bw.write("Year: Second Year");

            bw.close();

            System.out.println("File Written Successfully");

        } catch (IOException e) {
            System.out.println("File Error");
        }
    }
}

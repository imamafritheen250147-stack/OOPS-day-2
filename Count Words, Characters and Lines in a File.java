
import java.io.*;

public class FileStatistics {
    public static void main(String[] args) {

        int lines = 0;
        int words = 0;
        int characters = 0;

        try {
            BufferedReader br =
                new BufferedReader(new FileReader("data.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                lines++;

                characters += line.length();

                String trimmed = line.trim();

                if (!trimmed.isEmpty()) {
                    words += trimmed.split("\\s+").length;
                }
            }

            br.close();

            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters: " + characters);

        } catch (IOException e) {
            System.out.println("File Error");
        }
    }
}

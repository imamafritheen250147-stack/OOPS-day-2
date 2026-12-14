
import java.util.*;

public class WordFrequency {
    public static void main(String[] args) {

        String text = "java is easy and java is useful";

        String words[] = text.split(" ");

        HashMap<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        System.out.println("Word Frequencies:");

        for (Map.Entry<String, Integer> e :
                map.entrySet()) {
            System.out.println(e.getKey() + " : " +
                    e.getValue());
        }
    }
}


import java.util.*;

public class Main {
    public static void main(String[] args) {
        String names = "Arun,Bala,Kumar,Imam";

        StringTokenizer st =
            new StringTokenizer(names, ",");

        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken());
        }
    }
}

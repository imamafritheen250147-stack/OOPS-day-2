
import java.util.*;

public class PrinterQueue {
    public static void main(String[] args) {

        Queue<String> printer = new LinkedList<>();

        printer.add("Document1");
        printer.add("Document2");
        printer.add("Document3");

        System.out.println("Print Queue: " + printer);

        System.out.println("Printing: " +
                printer.poll());

        System.out.println("Remaining Queue: " + printer);
    }
}

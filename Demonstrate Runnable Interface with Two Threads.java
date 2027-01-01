
class Task1 implements Runnable {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Task A: " + i);
        }
    }
}

class Task2 implements Runnable {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Task B: " + i);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(new Task1());
        Thread t2 = new Thread(new Task2());

        t1.start();
        t2.start();
    }
}

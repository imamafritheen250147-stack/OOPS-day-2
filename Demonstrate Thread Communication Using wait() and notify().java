
class Data {
    int value;
    boolean available = false;

    synchronized void produce(int v)
            throws InterruptedException {
        while (available) {
            wait();
        }

        value = v;
        available = true;

        System.out.println("Produced: " + value);
        notify();
    }

    synchronized void consume()
            throws InterruptedException {
        while (!available) {
            wait();
        }

        System.out.println("Consumed: " + value);
        available = false;

        notify();
    }
}

public class Main {
    public static void main(String[] args) {
        Data d = new Data();

        Thread producer = new Thread(() -> {
            try {
                d.produce(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                d.consume();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        consumer.start();
        producer.start();
    }
}

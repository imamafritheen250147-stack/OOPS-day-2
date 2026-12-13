
public class CircularQueue {

    int size = 5;
    int queue[] = new int[size];

    int front = -1;
    int rear = -1;

    void insert(int value) {

        if ((rear + 1) % size == front) {
            System.out.println("Queue Overflow");
            return;
        }

        if (front == -1)
            front = 0;

        rear = (rear + 1) % size;
        queue[rear] = value;

        System.out.println(value + " Inserted");
    }

    void delete() {

        if (front == -1) {
            System.out.println("Queue Underflow");
            return;
        }

        System.out.println("Deleted: " + queue[front]);

        if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % size;
        }
    }

    void display() {

        if (front == -1) {
            System.out.println("Queue Empty");
            return;
        }

        System.out.print("Queue: ");

        int i = front;

        while (true) {
            System.out.print(queue[i] + " ");

            if (i == rear)
                break;

            i = (i + 1) % size;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        CircularQueue q = new CircularQueue();

        q.insert(10);
        q.insert(20);
        q.insert(30);

        q.display();

        q.delete();

        q.insert(40);
        q.display();
    }
}

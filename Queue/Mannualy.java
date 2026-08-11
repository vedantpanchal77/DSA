

public class QueueEnqueueDequeue {

    static int[] queue = new int[5];

    static int front = 0;
    static int rear = -1;

    static void enqueue(int value) {

        if (rear == queue.length - 1) {
            System.out.println("Queue is Full");
            return;
        }

        rear++;
        queue[rear] = value;

        System.out.println(value + " inserted");
    }

    static void dequeue() {

        if (front > rear) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println(queue[front] + " removed");
        front++;
    }

    static void display() {

        if (front > rear) {
            System.out.println("Queue is Empty");
            return;
        }

        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        enqueue(10);
        enqueue(20);
        enqueue(30);

        System.out.print("Queue: ");
        display();

        dequeue();

        System.out.print("Queue after dequeue: ");
        display();

        enqueue(40);

        System.out.print("Queue: ");
        display();
    }
}
// All basic Queue operations using Java's inbuilt Queue.

import java.util.*;

public class QueueBasic2 {

    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        // 1. Enqueue Operation
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);

        // 2. Print Queue
        System.out.println("Queue: " + queue);

        // 3. Peek / Front Operation
        System.out.println("Front Element: " + queue.peek());

        // 4. Check Queue Empty
        System.out.println("Is Queue Empty? " + queue.isEmpty());

        // 5. Check Queue Full
        // Java's LinkedList Queue does not have a fixed capacity,
        // so it is practically not considered full.
        System.out.println("Is Queue Full? No fixed limit with LinkedList");

        // 6. Queue Size
        System.out.println("Queue Size: " + queue.size());

        // 7. Search an Element
        int search = 30;

        if (queue.contains(search)) {
            System.out.println(search + " is present");
        } else {
            System.out.println(search + " is not present");
        }

        // 8. Dequeue Operation
        int removed = queue.remove();
        System.out.println("Removed Element: " + removed);

        System.out.println("Queue after Dequeue: " + queue);

        // 9. Display Queue
        System.out.print("Display Queue: ");

        for (int element : queue) {
            System.out.print(element + " ");
        }

        System.out.println();

        // 10. Reverse Queue
        Stack<Integer> stack = new Stack<>();

        while (!queue.isEmpty()) {
            stack.push(queue.remove());
        }

        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }

        System.out.println("Reversed Queue: " + queue);

        
    }
}
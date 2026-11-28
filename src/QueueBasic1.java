
import java.util.*;
public class QueueBasic1 {
    static void main() {
        Queue<Integer> queue = new LinkedList<>();

        // Insert elements
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.offer(40);

        System.out.println("Queue: " + queue);

        // Front element
        System.out.println("Peek: " + queue.peek());

        // Delete element
        System.out.println("Poll: " + queue.poll());

        // Remove element
        System.out.println("Remove: " + queue.remove());

        // Size
        System.out.println("Size: " + queue.size());

        // Check element
        System.out.println("Contains 30: " + queue.contains(30));

        // Check empty
        System.out.println("Is Empty: " + queue.isEmpty());

        // Final Queue
        System.out.println("Final Queue: " + queue);

        // Clear
        queue.clear();

        System.out.println("After Clear: " + queue);
    }

    }

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class QueueBasic2 {
    static void main(String[] args) {
        Queue<Integer> q1 = new ArrayBlockingQueue<>(4);
        q1.add(10);
        q1.add(20);
        q1.add(30);
        q1.add(40);
        System.out.println(q1);
        // Remove
        System.out.println("Removed: " + q1.poll());

        // Offer
        System.out.println("Offer: " + q1.offer(50));




    }
}

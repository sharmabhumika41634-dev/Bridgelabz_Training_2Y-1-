package Queue.StackImpQueue;

import java.util.LinkedList;
import java.util.Queue;

public class StackImpQueue {
    Queue<Integer> q1 = new LinkedList<>();
    Queue<Integer> q2 = new LinkedList<>();

    // Push Operation
    public void push(int data) {

        q2.offer(data);

        while (!q1.isEmpty()) {
            q2.offer(q1.poll());
        }

        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }

    // Pop Operation
    public int pop() {
        if (q1.isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }

        return q1.poll();
    }

    // Top Operation
    public int top() {
        if (q1.isEmpty()) {
            return -1;
        }

        return q1.peek();
    }

    public static void main(String[] args) {

        StackImpQueue s = new StackImpQueue();

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);

        System.out.println("Top: " + s.top());
        System.out.println("Pop: " + s.pop());
        System.out.println("Pop: " + s.pop());
        System.out.println("Top: " + s.top());
    }
}

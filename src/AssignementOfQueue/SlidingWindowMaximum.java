package AssignementOfQueue;
import java.util.*;
public class SlidingWindowMaximum {
    public static int[] maxSlidingWindow(int[] arr, int k) {

        Deque<Integer> dq = new LinkedList<>();

        int[] result = new int[arr.length - k + 1];

        for (int i = 0; i < arr.length; i++) {

            while (!dq.isEmpty() && dq.peek() <= i - k) {
                dq.poll();
            }

            while (!dq.isEmpty() &&
                    arr[dq.peekLast()] <= arr[i]) {
                dq.pollLast();
            }

            dq.offer(i);

            if (i >= k - 1) {
                result[i - k + 1] = arr[dq.peek()];
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};

        int k = 3;

        System.out.println(
                Arrays.toString(maxSlidingWindow(arr, k))
        );
    }
}

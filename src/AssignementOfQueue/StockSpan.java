package AssignementOfQueue;
import java.util.*;
public class StockSpan {
    public static void calculateSpan(int[] price) {

        Stack<Integer> s = new Stack<>();

        for (int i = 0; i < price.length; i++) {

            while (!s.isEmpty() &&
                    price[s.peek()] <= price[i]) {
                s.pop();
            }

            int span;

            if (s.isEmpty()) {
                span = i + 1;
            } else {
                span = i - s.peek();
            }

            System.out.print(span + " ");

            s.push(i);
        }
    }

    public static void main(String[] args) {

        int[] price = {100, 80, 60, 70, 60, 75, 85};

        calculateSpan(price);
    }
}

package AssignementOfQueue;
import java.util.*;
public class PairWithGivenSum {
    public static boolean findPair(int[] arr, int target) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {

            int required = target - num;

            if (set.contains(required)) {
                return true;
            }

            set.add(num);
        }

        return false;
    }

    public static void main(String[] args) {

        int[] arr = {2, 7, 11, 15};

        int target = 9;

        System.out.println(findPair(arr, target));
    }
}

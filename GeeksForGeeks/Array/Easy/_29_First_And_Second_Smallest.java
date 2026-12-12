import java.util.ArrayList;
import java.util.List;

public class _29_First_And_Second_Smallest {

    public static ArrayList<Integer> minAnd2ndMin(int[] arr) {
        // code here
        if (arr == null || arr.length < 2) {
            return new ArrayList<>(List.of(-1));
        }

        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < smallest) {
                secondSmallest = smallest;
                smallest = arr[i];
            } else if (arr[i] < secondSmallest && arr[i] != smallest) {
                secondSmallest = arr[i];
            }
        }

        if (secondSmallest == Integer.MAX_VALUE) {
            return new ArrayList<>(List.of(-1));
        }

        return new ArrayList<>(List.of(smallest, secondSmallest));
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 1, 1, 1 };

        System.out.println(minAnd2ndMin(myArray));
    }
}

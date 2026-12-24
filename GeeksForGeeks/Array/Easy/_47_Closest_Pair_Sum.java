import java.util.ArrayList;
import java.util.Arrays;

public class _47_Closest_Pair_Sum {

    public static ArrayList<Integer> sumClosest(int[] arr, int target) {
        // code here
        if (arr == null || arr.length < 2) {
            return new ArrayList<Integer>() {
            };
        }

        Arrays.sort(arr);
        int minDifference = Integer.MAX_VALUE;
        ArrayList<Integer> result = new ArrayList<>();

        int i = 0;
        int j = arr.length - 1;

        while (i < j) {
            int currentSum = arr[i] + arr[j];
            int currentDifference = Math.abs(currentSum - target);
            int currentMin = arr[i];
            int currentMax = arr[j];

            if (currentDifference < minDifference) {
                if (result.isEmpty()) {
                    result.add(0, currentMin);
                    result.add(1, currentMax);
                } else {
                    result.set(0, currentMin);
                    result.set(1, currentMax);
                }
                minDifference = currentDifference;
            } else if (currentDifference == minDifference) {
                if (result.isEmpty()) {
                    result.add(0, currentMin);
                    result.add(1, currentMax);
                } else {
                    if (Math.abs(currentMax - currentMin) > Math.abs(result.get(0) - result.get(1))) {
                        result.set(0, currentMin);
                        result.set(1, currentMax);
                    }
                }
            }

            if (currentSum < target) {
                i++;
            } else if (currentSum > target) {
                j--;
            } else {
                break;
            }
        }

        return result;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 10141, 20639, 21664, 22289, 30024 };

        System.out.println(sumClosest(myArray, 3));
    }
}

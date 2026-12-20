import java.util.HashSet;

public class _42_4_Sum_To_X {

    public static boolean fourSum(int[] arr, int x) {
        // code here
        if (arr == null || arr.length < 4) {
            return false;
        }

        HashSet<Integer> seenPairSums = new HashSet<>();

        for (int i = 1; i < arr.length - 1; i++) {

            for (int j = i + 1; j < arr.length; j++) {
                int currentSum = arr[i] + arr[j];
                int requiredSum = x - currentSum;

                if (seenPairSums.contains(requiredSum)) {
                    return true;
                }
            }

            for (int k = 0; k < i; k++) {
                int leftSum = arr[k] + arr[i];
                seenPairSums.add(leftSum);
            }
        }

        return false;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 1, 2, 3, 4, 5 };

        System.out.println(fourSum(myArray, 50));
    }
}
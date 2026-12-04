import java.util.HashSet;

public class _14_Two_Distinct_Sum_Equal_Target {

    public static boolean twoSum(int arr[], int target) {
        // code here
        if (arr == null || arr.length < 2) {
            return false;
        }
        HashSet<Integer> seenNumbers = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            int requiredSum = target - arr[i];

            if (seenNumbers.contains(requiredSum)) {
                return true;
            }

            seenNumbers.add(arr[i]);
        }

        return false;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 0, -1, 2, -3, 1 };

        System.out.println(twoSum(myArray, -2));
    }
}

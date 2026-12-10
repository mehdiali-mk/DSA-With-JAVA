import java.util.Arrays;

public class _26_Max_Value_Permutation {

    public static int maxValue(int arr[]) {
        // Complete the function
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int maxProductSum = 0;
        Arrays.sort(arr);

        for (int i = 1; i < arr.length; i++) {
            maxProductSum += arr[i] * i;
        }

        return maxProductSum;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 5, 3, 2, 4, 1 };

        System.out.println(maxValue(myArray));
    }
}
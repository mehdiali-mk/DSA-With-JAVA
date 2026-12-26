public class _52_Two_Equal_Sum_Sub_Arrays {

    public static boolean canSplit(int arr[]) {
        // code here
        if (arr == null || arr.length < 2) {
            return false;
        }

        long totalSum = 0;

        for (int i = 0; i < arr.length; i++) {
            totalSum += arr[i];
        }

        if (totalSum % 2 != 0) {
            return false;
        }

        long leftSum = 0;

        for (int i = 0; i < arr.length; i++) {
            leftSum += arr[i];
            long rightSum = totalSum - leftSum;

            if (leftSum == rightSum) {
                return true;
            }
        }

        return false;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 1, 2, 3, 4, 5, 5 };

        System.out.println(canSplit(myArray));
    }
}
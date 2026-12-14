public class _33_Smallest_Sub_Array_Sum {

    public static int smallestSubWithSum(int x, int[] arr) {
        // code here
        if (arr == null || arr.length == 0) {
            return -1;
        }
        int start = 0;
        int currentSum = 0;
        int minLength = Integer.MAX_VALUE;

        for (int end = 0; end < arr.length; end++) {
            currentSum += arr[end];

            // Shrink the window from the left while the sum is strictly greater than x
            while (currentSum > x) {
                int currentWindowLength = end - start + 1;
                minLength = Math.min(minLength, currentWindowLength);

                currentSum -= arr[start];
                start++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            return 0;
        }

        return minLength;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 1, 10, 5, 2, 7 };

        System.out.println(smallestSubWithSum(100, myArray));
    }
}

public class _51_Max_Consecutive_Bits {

    public static int maxConsecBits(int[] arr) {
        // code here
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int maxCount = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int currentCount = 1;

            while (i < arr.length - 1 && arr[i] == arr[i + 1]) {
                currentCount++;
                i++;
            }

            maxCount = Math.max(maxCount, currentCount);
        }

        return maxCount;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 0, 0, 0, 0 };

        System.out.println(maxConsecBits(myArray));
    }
}

public class _39_Count_Zeros_In_Sorted {

    public static int countZeroes(int[] arr) {
        // code here
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int startIndex = 0;
        int endIndex = arr.length - 1;
        int zeroIndex = -1;
        while (startIndex <= endIndex) {
            int mid = (startIndex + endIndex) / 2;

            System.out.println(startIndex + " " + " " + mid + " " + endIndex);

            if (arr[mid] == 0) {
                zeroIndex = mid;
                endIndex = mid - 1;
            } else {
                startIndex = mid + 1;
            }
        }

        if (zeroIndex == -1) {
            return 0;
        }

        return arr.length - zeroIndex;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 1, 1, 1, 1 };

        System.out.println(countZeroes(myArray));
    }
}

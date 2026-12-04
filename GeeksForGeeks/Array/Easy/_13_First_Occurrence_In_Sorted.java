public class _13_First_Occurrence_In_Sorted {

    public static int firstSearch(int[] arr, int k) {
        // Code Here
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int startIndex = 0;
        int endIndex = arr.length - 1;
        int result = -1;

        while (startIndex <= endIndex) {
            int midIndex = startIndex + (endIndex - startIndex) / 2;

            if (arr[midIndex] == k) {
                result = midIndex;
                endIndex = midIndex - 1;
            } else if (arr[midIndex] > k) {
                endIndex = midIndex - 1;
            } else {
                startIndex = midIndex + 1;
            }
        }

        return result;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 1, 1, 1, 1, 2 };

        System.out.println(firstSearch(myArray, 1));
    }
}

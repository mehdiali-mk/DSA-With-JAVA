public class _28_Bitonic_Array {

    public static int findMaximum(int[] arr) {
        // code here
        if (arr == null || arr.length == 0) {
            return -1;
        }

        if (arr.length == 1 || arr[0] > arr[1]) {
            return arr[0];
        }

        if (arr[arr.length - 1] > arr[arr.length - 2]) {
            return arr[arr.length - 1];
        }

        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = (start + end) / 2;

            if ((arr[mid - 1] < arr[mid]) && (arr[mid] < arr[mid + 1])) {
                start = mid + 1;
            } else if ((arr[mid - 1] > arr[mid]) && (arr[mid] > arr[mid + 1])) {
                end = mid - 1;
            } else {
                return arr[mid];
            }
        }

        return -1;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 120, 100, 80, 20, 0 };

        System.out.println(findMaximum(myArray));
    }
}

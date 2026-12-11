public class _27_Transition_Point {

    public static int transitionPoint(int arr[]) {
        // code here
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = (start + end) / 2;

            if (arr[mid] == 1 && (mid == 0 || arr[mid - 1] == 0)) {
                return mid;
            }

            if (arr[mid] == 0) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 1, 1, 1 };

        System.out.println(transitionPoint(myArray));
    }
}

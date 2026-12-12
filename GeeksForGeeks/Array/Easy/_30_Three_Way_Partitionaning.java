public class _30_Three_Way_Partitionaning {

    public static void threeWayPartition(int arr[], int a, int b) {
        // code here
        if (arr == null || arr.length == 0) {
            return;
        }

        int low = 0;
        int mid = 0;
        int high = arr.length - 1;

        while (mid <= high) {
            if (arr[mid] < a) {
                int temp = arr[mid];
                arr[mid] = arr[low];
                arr[low] = temp;
                mid++;
                low++;
            } else if (arr[mid] >= a && arr[mid] <= b) {
                mid++;
            } else {
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;
                high--;
            }
        }
    }

    public static void displayArray(int array[]) {
        System.out.print("Array Element = [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(" " + array[i] + (i != array.length - 1 ? ", " : " "));

        }
        System.out.println("]");
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 1, 4, 3, 6, 2, 1 };

        displayArray(myArray);
        threeWayPartition(myArray, 1, 3);
        displayArray(myArray);
    }
}

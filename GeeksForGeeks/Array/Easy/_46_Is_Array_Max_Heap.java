public class _46_Is_Array_Max_Heap {

    public static boolean isMaxHeap(int[] arr) {
        // code here
        if (arr == null || arr.length == 0) {
            return false;
        }

        int skip = 0;
        int arrayLength = arr.length;
        for (int i = 0; i < (arrayLength + 1) / 2; i++) {
            int currentChildIndex = i + skip + 1;

            if (currentChildIndex < arrayLength && arr[i] < arr[currentChildIndex]) {
                return false;
            }

            if ((currentChildIndex + 1) < arrayLength && arr[i] < arr[currentChildIndex + 1]) {
                return false;
            }

            skip++;
        }

        return true;

    }

    public static void main(String args[]) {

        int myArray[] = new int[] { 90, 15, 10, 7, 12, 11 };

        System.out.println(isMaxHeap(myArray));
    }
}
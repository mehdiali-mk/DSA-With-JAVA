public class _4_Reverse_An_Array {

    public static void reverseArray(int arr[]) {
        // code here
        for (int i = 0, j = arr.length - 1; i < (arr.length + 1) / 2; i++, j--) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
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
        int myArray[] = new int[] { 1, 2, 3, 4, 5, 6 };
        displayArray(myArray);
        reverseArray(myArray);
        displayArray(myArray);
    }
}

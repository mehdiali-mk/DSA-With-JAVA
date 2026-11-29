public class _5_Move_All_Negatives_To_End {

    public static void segregateElements(int[] arr) {
        // code here
        if (arr == null || arr.length <= 1) {
            return;
        }

        int[] temp = new int[arr.length];
        int index = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 0) {
                temp[index++] = arr[i];
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                temp[index++] = arr[i];
            }
        }

        for (int i = 0; i < arr.length; i++) {
            arr[i] = temp[i];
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

        int myArray[] = new int[] { 1, -1, 3, 2, -7, -5, 11, 6 };

        displayArray(myArray);
        segregateElements(myArray);
        displayArray(myArray);
    }
}

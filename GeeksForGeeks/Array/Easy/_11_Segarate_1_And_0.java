public class _11_Segarate_1_And_0 {

    public static void segregate0and1(int[] arr) {
        // code here
        if (arr == null || arr.length == 0) {
            return;
        }

        int sum = 0;
        for (int element : arr) {
            sum += element;
        }

        int zerosCount = arr.length - sum;

        for (int i = 0; i < zerosCount; i++) {
            arr[i] = 0;
        }

        for (int i = zerosCount; i < arr.length; i++) {
            arr[i] = 1;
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
        int myArray[] = new int[] { 0, 1, 0, 1, 0, 0, 1, 1, 1, 0 };

        displayArray(myArray);
        segregate0and1(myArray);
        displayArray(myArray);
    }
}

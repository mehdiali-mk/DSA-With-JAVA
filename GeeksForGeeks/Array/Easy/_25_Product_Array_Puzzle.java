public class _25_Product_Array_Puzzle {

    public static int[] productExceptSelf(int arr[]) {
        // code here
        if (arr == null || arr.length == 0) {
            return new int[] {};
        }

        int totalProduct = 1;
        int totalZeroCount = 0;
        for (int element : arr) {
            if (element == 0) {
                totalZeroCount++;
            } else {
                totalProduct *= element;
            }
        }

        int result[] = new int[arr.length];

        if (totalZeroCount < 2) {
            for (int i = 0; i < arr.length; i++) {
                if (totalZeroCount == 1 && arr[i] != 0) {
                    result[i] = 0;
                } else if (totalZeroCount == 1) {
                    result[i] = totalProduct;
                } else {
                    result[i] = totalProduct / arr[i];
                }
            }
        }

        return result;
    }

    public static void displayArray(int array[]) {
        System.out.print("Array Element = [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(" " + array[i] + (i != array.length - 1 ? ", " : " "));

        }
        System.out.println("]");
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 10, 3, 5, 6, 2 };

        displayArray(myArray);
        displayArray(productExceptSelf(myArray));
    }
}
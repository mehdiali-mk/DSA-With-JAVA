public class _10_Floor_Ceil {

    public static int[] getFloorAndCeil(int x, int[] arr) {
        // code here
        if (arr == null || arr.length == 0) {
            return new int[] { -1, -1 };
        }

        int floor = Integer.MIN_VALUE;
        int ceil = Integer.MAX_VALUE;

        for (int element : arr) {
            if (element <= x) {
                if (element > floor) {
                    floor = element;
                }
            }
            if (element >= x) {
                if (element < ceil) {
                    ceil = element;
                }
            }
        }

        floor = (floor != Integer.MIN_VALUE) ? floor : -1;
        ceil = (ceil != Integer.MAX_VALUE) ? ceil : -1;
        return new int[] { floor, ceil };
    }

    public static void displayArray(int array[]) {
        System.out.print("Array Element = [");
        for (int i = 0; i < array.length; i++) {
            System.out.print(" " + array[i] + (i != array.length - 1 ? ", " : " "));

        }
        System.out.println("]");
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 5, 6, 8, 9, 6, 5, 5, 6 };

        displayArray(getFloorAndCeil(7, myArray));
    }
}
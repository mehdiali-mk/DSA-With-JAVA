import java.util.Arrays;

public class _8_Get_Second_Largest_Number {

    public static int getSecondLargest(int[] arr) {
        // code here
        int largest = -1;
        int secondLargest = -1;

        for (int num : arr) {
            if (num > largest) {

                secondLargest = largest;

                largest = num;
            } else if (num > secondLargest && num != largest) {

                secondLargest = num;
            }
        }

        return secondLargest;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 12, 35, 1, 10, 34, 1 };

        System.out.println(getSecondLargest(myArray));
    }
}

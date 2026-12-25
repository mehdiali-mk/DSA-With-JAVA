import java.util.Arrays;

public class _50_Quries_To_Count_Smaller {

    public static int[] countElements(int a[], int b[], int query[]) {
        // code here
        if (a == null || a.length == 0 || b == null || b.length == 0) {
            return new int[] {};
        }

        int result[] = new int[query.length];
        Arrays.sort(b);

        displayArray(b);

        for (int i = 0; i < query.length; i++) {
            int index = query[i];

            if (index >= 0 && index < a.length) {
                int currentElement = a[index];

                int start = 0;
                int end = b.length - 1;
                int lessIndex = -1;

                while (start <= end) {
                    int mid = (start + end) / 2;

                    if (b[mid] <= currentElement) {
                        lessIndex = mid;
                        start = mid + 1;
                    } else {
                        end = mid - 1;
                    }
                }

                result[i] = lessIndex + 1;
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
        int myArray1[] = new int[] { 1, 1, 5, 5 };
        int myArray2[] = new int[] { 0, 1, 2, 3 };
        int query[] = new int[] { 0, 1, 2, 3 };

        displayArray(countElements(myArray1, myArray2, query));
    }
}
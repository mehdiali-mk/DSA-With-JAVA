import java.util.ArrayList;

public class _21_Remove_Duplicates_in_Sorted {

    public static ArrayList<Integer> removeDuplicates(int[] arr) {
        // code here
        if (arr == null || arr.length == 0) {
            return new ArrayList<>();
        }

        ArrayList<Integer> result = new ArrayList<>();

        result.add(arr[0]);
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[i - 1]) {
                result.add(arr[i]);
            }
        }

        return result;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 2, 2, 2, 2, 2 };

        System.out.println(removeDuplicates(myArray));

    }
}

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class _31_All_Target_Pairs_With_2_Arrays {

    static class pair {
        long first, second;

        public pair(long first, long second) {
            this.first = first;
            this.second = second;
        }
    }

    public static pair[] allPairs(int target, int arr1[], int arr2[]) {
        if (arr1 == null || arr1.length == 0 || arr2 == null || arr2.length == 0) {
            return new pair[] {};
        }

        HashMap<Integer, Integer> myHashMap = new HashMap<>();
        ArrayList<pair> myPairs = new ArrayList<>();

        for (int element : arr2) {
            myHashMap.put(element, myHashMap.getOrDefault(element, 0) + 1);
        }

        Arrays.sort(arr1);

        for (int element : arr1) {
            int difference = target - element;

            if (myHashMap.containsKey(difference)) {
                int count = myHashMap.get(difference);
                for (int i = 0; i < count; i++) {
                    myPairs.add(new pair(element, difference));
                }
            }
        }

        return myPairs.toArray(new pair[0]);
    }

    // public static void displayArray(int array[]) {
    //     System.out.print("Array Element = [");
    //     for (int i = 0; i < array.length; i++) {
    //         System.out.print(" " + array[i].first + " " + array[i].second+ (i != array.length - 1 ? ", " : " "));

    //     }
    //     System.out.println("]");
    // }

    public static void main(String args[]) {
        int myArray1[] = new int[] { 1, 2, 4, 5, 7 };
        int myArray2[] = new int[] { 5, 6, 3, 4, 8 };

        pair myPairs[] = allPairs(9, myArray1, myArray2);

    }
}
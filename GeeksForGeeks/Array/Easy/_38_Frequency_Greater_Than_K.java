import java.util.HashMap;

public class _38_Frequency_Greater_Than_K {

    public static int countOccurence(int[] arr, int k) {
        // code here
        if (arr == null || arr.length == 0) {
            return 0;
        }

        HashMap<Integer, Integer> myHashMap = new HashMap<>();

        for (int element : arr) {
            myHashMap.put(element, myHashMap.getOrDefault(element, 0) + 1);
        }

        int frequencyLimit = arr.length / k;
        int count = 0;
        for (int value : myHashMap.values()) {
            if (value > frequencyLimit) {
                count++;
            }
        }

        return count;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 3, 1, 2, 2, 1, 2, 3, 3 };

        System.out.println(countOccurence(myArray, 4));
    }
}
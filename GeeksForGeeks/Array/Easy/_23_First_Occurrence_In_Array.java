import java.util.HashMap;

public class _23_First_Occurrence_In_Array {

    public static int firstRepeated(int[] arr) {
        // code here
        if (arr == null || arr.length == 0) {
            return -1;
        }

        HashMap<Integer, Integer> myHashMap = new HashMap<>();

        for (int element : arr) {
            myHashMap.put(element, myHashMap.getOrDefault(element, 0) + 1);
        }

        for (int i = 0; i < arr.length; i++) {
            if (myHashMap.get(arr[i]) > 1) {
                return i + 1;
            }
        }

        return -1;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 1, 5, 3, 4, 3, 5, 6 };

        System.out.println(firstRepeated(myArray));
    }
}

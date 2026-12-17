import java.util.HashMap;

public class _35_First_Non_Repeating_Element {

    public static int firstNonRepeating(int[] arr) {
        // code here
        if (arr == null || arr.length == 0) {
            return 0;
        }

        HashMap<Integer, Integer> myHashMap = new HashMap<>();

        for (int element : arr) {
            myHashMap.put(element, myHashMap.getOrDefault(element, 0) + 1);
        }

        for (int element : arr) {
            if (myHashMap.get(element) == 1) {
                return element;
            }
        }

        return 0;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 1, 1, 1 };

        System.out.println(firstNonRepeating(myArray));
    }
}
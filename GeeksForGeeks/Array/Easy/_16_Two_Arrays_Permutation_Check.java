import java.util.HashMap;

public class _16_Two_Arrays_Permutation_Check {

    public static boolean checkPermutation(int[] a, int[] b) {
        // code here
        if (a == null || b == null || a.length == 0 || b.length == 0) {
            return false;
        }

        HashMap<Integer, Integer> myHashMap = new HashMap<>();

        for (int element : a) {
            myHashMap.put(element, myHashMap.getOrDefault(element, 0) + 1);
        }

        for (int element : b) {
            if (!myHashMap.containsKey(element)) {
                return false;
            }

            int count = myHashMap.get(element);
            if (count == 1) {
                myHashMap.remove(element);
            } else {
                myHashMap.put(element, count - 1);
            }
        }

        return myHashMap.isEmpty();
    }

    public static void main(String args[]) {
        int myArray1[] = new int[] { 1, 2, 5, 4, 0 };
        int myArray2[] = new int[] { 2, 4, 5, 0, 1 };

        System.out.println(checkPermutation(myArray1, myArray2));
    }
}

import java.util.ArrayList;
import java.util.HashSet;

public class _45_Missing_In_First_Array {

    public static ArrayList<Integer> findMissing(int[] a, int[] b) {
        // code here
        if (a == null || a.length == 0 || b == null || b.length == 0) {
            return new ArrayList<>();
        }

        HashSet<Integer> myHashSet = new HashSet<>();
        ArrayList<Integer> result = new ArrayList<>();

        for (int element : b) {
            myHashSet.add(element);
        }

        for (int element : a) {
            if (!myHashSet.contains(element)) {
                result.add(element);
            }
        }

        return result;
    }

    public static void main(String args[]) {
        int myArray1[] = new int[] { 1, 2, 3, 4, 5, 10 };
        int myArray2[] = new int[] { 2, 3, 1, 0, 5 };

        System.out.println(findMissing(myArray1, myArray2));
    }
}

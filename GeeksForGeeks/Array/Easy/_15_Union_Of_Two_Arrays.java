import java.util.ArrayList;
import java.util.HashSet;

public class _15_Union_Of_Two_Arrays {

    public static ArrayList<Integer> findUnion(int[] a, int[] b) {
        // code here

        if (a == null || a.length == 0 || b == null || b.length == 0) {
            return new ArrayList<>();
        }

        HashSet<Integer> myHashSet = new HashSet<>();

        for (int element : a) {
            myHashSet.add(element);
        }

        for (int element : b) {
            myHashSet.add(element);
        }

        return new ArrayList<>(myHashSet);
    }

    public static void main(String args[]) {
        int myArray1[] = new int[] { 1, 2, 3, 2, 1 };
        int myArray2[] = new int[] { 3, 2, 2, 3, 3, 2 };

        System.out.println(findUnion(myArray1, myArray2));
    }
}

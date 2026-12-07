import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class _20_Intersection_Of_Two_Arrays {

    public static ArrayList<Integer> findIntersection(int[] a, int[] b) {
        // code here

        if (a == null || a.length == 0 || b == null || b.length == 0) {
            return new ArrayList<>();
        }

        HashSet<Integer> myHashSet = new HashSet<>();

        for (int element : b) {
            myHashSet.add(element);
        }

        ArrayList<Integer> myArrayList = new ArrayList<>();

        for (int element : a) {
            if (myHashSet.contains(element)) {
                myArrayList.add(element);
            }
        }

        return myArrayList;
    }

    public static void main(String args[]) {
        int myArray1[] = new int[] { 1, 2, 4, 3, 5, 6 };
        int myArray2[] = new int[] { 3, 4, 5, 6, 7 };

        System.out.println(findIntersection(myArray1, myArray2));
    }
}

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class _41_Pairs_With_Positive_Negative_Numbers {

    public static List<Integer> posNegPair(int[] arr) {
        // code here
        if (arr == null || arr.length == 0) {
            return new ArrayList<Integer>() {
            };
        }

        HashMap<Integer, Integer> myHashMap = new HashMap<>();

        for (int element : arr) {
            myHashMap.put(element, myHashMap.getOrDefault(element, 0) + 1);
        }

        ArrayList<Integer> result = new ArrayList<>();

        for (int element : arr) {
            if (element == 0 || myHashMap.get(-element) == null) {
                continue;
            }
            if (myHashMap.get(element) > 0 && myHashMap.get(-element) > 0) {
                result.add(element);
                result.add(-element);
                myHashMap.put(element, myHashMap.get(element) - 1);
                myHashMap.put(-element, myHashMap.get(-element) - 1);
            }
        }

        return result;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { -4, 0, -4, 0, 4, 2 };

        System.out.println(posNegPair(myArray));
    }
}

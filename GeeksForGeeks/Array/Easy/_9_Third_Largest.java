import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class _9_Third_Largest {
    public static int thirdLargest(List<Integer> arr) {
        // code here
        if (arr.size() < 3) {
            return -1;
        }
        Collections.sort(arr);

        return arr.get(arr.size() - 3);
    }

    public static void main(String args[]) {
        List<Integer> myArray = new ArrayList<>(List.of(2, 4, 1, 3, 5));

        System.out.println(thirdLargest(myArray));
    }
}
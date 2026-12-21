import java.util.ArrayList;

public class _44_Add_One {

    public static ArrayList<Integer> addOne(int[] arr) {
        // code here
        if (arr == null || arr.length == 0) {
            return new ArrayList<>();
        }

        int arrayLength = arr.length;
        int currentCarry = 0;
        ArrayList<Integer> result = new ArrayList<>();

        int i = arr.length - 2;

        if (arr[arrayLength - 1] == 9) {
            currentCarry = 1;
            result.add(0);

            while (i >= 0 && arr[i] == 9) {
                result.add(0, 0);
                i--;
            }

            if (i == -1) {
                result.add(0, 1);
            } else {
                result.add(0, arr[i--] + 1);
                while (i >= 0) {
                    result.add(0, arr[i]);
                    i--;
                }
            }

        } else {
            result.add(arr[arrayLength - 1] + 1);
            while (i >= 0) {
                result.add(0, arr[i]);
                i--;
            }
        }

        return result;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 9, 1, 2 };

        System.out.println(addOne(myArray));
    }
}

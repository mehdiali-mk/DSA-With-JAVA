import java.util.ArrayList;

public class _49_Double_The_First_And_Make_Second_0 {

    public static ArrayList<Integer> modifyArray(int arr[]) {
        // code here
        if (arr == null || arr.length == 0) {
            return new ArrayList<>() {
            };
        }

        for (int i = 0; i < arr.length - 1; i++) {

            if (arr[i] != 0 && arr[i] == arr[i + 1]) {
                arr[i] = arr[i] * 2;
                arr[i + 1] = 0;
                i++;
            }
        }

        ArrayList<Integer> result = new ArrayList<>(arr.length);

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                result.add(arr[i]);
            }
        }

        while (result.size() < arr.length) {
            result.add(0);
        }

        return result;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 2, 2, 0, 4, 0, 8 };

        System.out.println(modifyArray(myArray));
    }
}

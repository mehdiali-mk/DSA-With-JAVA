public class _7_Find_Missing_In_Sequence {

    public static int missingNum(int arr[]) {
        // code here
        int totalSum = ((arr.length + 1) * (arr.length + 2)) / 2;

        for (int element : arr) {
            totalSum -= element;
        }

        return totalSum;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 1, 2, 3, 5 };

        System.out.println(missingNum(myArray));
    }
}
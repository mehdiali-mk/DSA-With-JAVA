public class _12_Equilibrium {

    public static int findEquilibrium(int arr[]) {
        // code here
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int totalSum = 0;

        for (int element : arr) {
            totalSum += element;
        }

        int leftSum = 0;
        for (int i = 0; i < arr.length; i++) {
            int rightSum = totalSum - leftSum - arr[i];

            if (leftSum == rightSum) {
                return i;
            }
            leftSum += arr[i];
        }

        return -1;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 1, 1, 1, 1 };

        System.out.println(findEquilibrium(myArray));
    }
}
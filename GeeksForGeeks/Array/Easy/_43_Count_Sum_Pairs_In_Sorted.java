public class _43_Count_Sum_Pairs_In_Sorted {

    public static int countPairs(int arr[], int target) {
        // Code Here
        if (arr == null || arr.length < 2) {
            return 0;
        }

        int pairsCount = 0;
        int i = 0;
        int j = arr.length - 1;

        while (i < j) {
            int sum = arr[i] + arr[j];

            if (sum == target) {

                if (arr[i] == arr[j]) {
                    int elementsInBetween = j - i + 1;
                    pairsCount += (elementsInBetween * (elementsInBetween - 1)) / 2;
                    break;
                }

                int leftCount = 1;
                while (i < j && arr[i] == arr[i + 1]) {
                    leftCount++;
                    i++;
                }

                int rightCount = 1;
                while (i < j && arr[j] == arr[j - 1]) {
                    rightCount++;
                    j--;
                }

                pairsCount += (leftCount * rightCount);

                i++;
                j--;
            } else if (sum > target) {
                j--;
            } else {
                i++;
            }
        }

        return pairsCount;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { -1, 1, 5, 5, 7 };

        System.out.println(countPairs(myArray, 6));
    }
}

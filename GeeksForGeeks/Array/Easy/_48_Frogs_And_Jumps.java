public class _48_Frogs_And_Jumps {

    public static int unvisitedLeaves(int arr[], int k) {
        // code here
        if (arr == null || arr.length == 0) {
            return 0;
        }

        boolean[] visited = new boolean[k + 1];

        for (int i = 0; i < arr.length; i++) {
            int strength = arr[i];

            if (strength <= k && !visited[strength]) {
                for (int j = strength; j <= k; j += strength) {
                    visited[j] = true;
                }
            }
        }

        int unvisitedCount = 0;
        for (int i = 1; i <= k; i++) {
            if (!visited[i]) {
                unvisitedCount++;
            }
        }

        return unvisitedCount;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 3, 2, 4 };

        System.out.println(unvisitedLeaves(myArray, 4));

    }
}

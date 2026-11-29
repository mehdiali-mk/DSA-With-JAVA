public class _6_Minimum_Distance {
    public static int minDist(int arr[], int x, int y) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int lastX = -1;
        int lastY = -1;
        int minDistance = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                lastX = i;

                if (lastY != -1) {
                    minDistance = Math.min(minDistance, Math.abs(lastX - lastY));
                }
            } else if (arr[i] == y) {
                lastY = i;

                if (lastX != -1) {
                    minDistance = Math.min(minDistance, Math.abs(lastX - lastY));
                }
            }
        }

        if (minDistance == Integer.MAX_VALUE) {
            return -1;
        }

        return minDistance;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 86, 39, 90, 67, 84, 66, 62 };

        System.out.println(minDist(myArray, 1, 2));

    }
}

public class _40_Buildings_With_Sunlight {

    public static int visibleBuildings(int[] arr) {
        // code here
        if (arr == null || arr.length == 0) {
            return 0;
        }

        int sunlightCount = 1;
        int tallestBuilding = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] >= tallestBuilding) {
                sunlightCount++;
                tallestBuilding = arr[i];
            }
        }

        return sunlightCount;
    }

    public static void main(String args[]) {
        int myArray[] = new int[] { 6, 2, 8, 4, 11, 13 };

        System.out.println(visibleBuildings(myArray));
    }
}
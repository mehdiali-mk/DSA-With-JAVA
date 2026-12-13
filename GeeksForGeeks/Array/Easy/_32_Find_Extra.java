public class _32_Find_Extra {
    public static int findExtra(int a[], int b[]) {
        // code here
        if (a == null || a.length == 0 || b == null || b.length == 0) {
            return -1;
        }

        for (int i = 0, j = a.length - 1; i <= a.length / 2; i++, j--) {
            if (a[i] != b[i]) {
                return i;
            } else if (a[j] != b[j - 1]) {
                return j;
            }
        }

        return -1;
    }

    public static void main(String args[]) {
        int myArray1[] = new int[] { 2, 4, 6, 8, 9, 10, 12 };
        int myArray2[] = new int[] { 2, 4, 6, 8, 10, 12 };

        System.out.println(findExtra(myArray1, myArray2));
    }
}

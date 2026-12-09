public class _24_Common_String_In_Array {
    public static String longestCommonPrefix(String arr[]) {
        // code here
        if (arr == null || arr.length == 0) {
            return "";
        }

        for (int i = 0; i < arr[0].length(); i++) {
            char currentCharacter = arr[0].charAt(i);

            for (int j = 1; j < arr.length; j++) {
                if (i != arr[j].length()) {
                    if (currentCharacter != arr[j].charAt(i)) {
                        return arr[0].substring(0, i);
                    }
                }
            }
        }

        return arr[0];
    }

    public static void main(String args[]) {
        String myString[] = new String[] { "geeksforgeeks", "geeks", "geek", "geezer" };

        System.out.println(longestCommonPrefix(myString));
    }
}
public class _19_Remove_Duplicates_From_String {

    public static String removeDuplicates(String s) {

        StringBuilder myStringBuilder = new StringBuilder();
        boolean isSeen[] = new boolean[128];

        for (int i = 0; i < s.length(); i++) {
            int currentCharacterIndex = s.charAt(i);
            if (!isSeen[currentCharacterIndex]) {
                myStringBuilder.append(s.charAt(i));
                isSeen[currentCharacterIndex] = true;
            }
        }

        return myStringBuilder.toString();
    }

    public static void main(String args[]) {
        System.out.println(removeDuplicates("geEksforGEeks"));
    }
}

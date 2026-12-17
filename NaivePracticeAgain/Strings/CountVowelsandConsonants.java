package NaivePracticeAgain.Strings;

import java.util.Arrays;

public class CountVowelsandConsonants {
    public static void main(String[] args) {
        String str = "qwertyuiopasdfghjklzxcvbnmQWERTYUIOPASDFGHJKLZXCVBNM";
        System.out.println(Arrays.toString(countVowelsAndConsonants(str)));
    }

    private static int[] countVowelsAndConsonants(String str) {
        int vCount = 0;
        int cCount = 0;

        for (int i = 0; i < str.length(); i++) {
            Character ch = str.charAt(i);
            if (Character.isLetter(ch)) {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'
                        || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                    vCount++;
                } else {
                    cCount++;
                }
            }
        }
        return new int[] { vCount, cCount };
    }
}

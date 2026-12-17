package NaivePracticeAgain.Strings;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicateCharsFromString {
    public static void main(String[] args) {
        String str = "rrrrrrrrrrrrrrrrrrr";
        str = str.toLowerCase();
        // str = removeDuplicateCharacters(str);
        // System.out.println(str);

        System.out.println(remove(str));
    }

    private static String removeDuplicateCharacters(String str) {
        Set<Character> set = new HashSet<>();
        for (int i = 0; i < str.length(); i++) {
            set.add(str.charAt(i));
        }
        String result = "";
        for (Character character : set) {
            result += character;
        }
        return result;
    }

    private static String remove(String str) {
        String result = "";
        int[] arr = new int[str.length()];
        // 0 for unvisited , 1 for can take , -1 for already occurred

        for (int i = 0; i < arr.length; i++) {
            char ch = str.charAt(i);
            if (arr[i] != -1) {
                arr[i] = 1;
                for (int j = i + 1; j < arr.length; j++) {
                    if (ch == str.charAt(j)) {
                        arr[j] = -1;
                    }
                }
            }
        }
        for (int i = 0; i < str.length(); i++) {
            if (arr[i] == 1) {
                result += str.charAt(i);
            }
        }

        return result;
    }
}

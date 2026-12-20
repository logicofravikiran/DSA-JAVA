package NaivePracticeAgain.Strings;

import java.util.LinkedHashMap;
import java.util.Map;

public class LongestStringWORepeatingChar {

    public static void main(String[] args) {
        String s = "pwwkew";
        System.out.println(lengthOfLongestSubstring(s));
    }

    private static int lengthOfLongestSubstring(String s) {

        int count = 0, maxCount = 0;
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (int i = 0; i < s.length(); i++) {
            if (map.containsKey(s.charAt(i))) {
                maxCount = Math.max(maxCount, count);
                count = 0;
            }
            map.put(s.charAt(i), i);
            count++;
        }

        return maxCount;
    }
}

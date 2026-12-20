package NaivePracticeAgain.Hashing;

import java.util.Map;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class CharHashing {
    public static void main(String[] args) {
        String str = "aaBBabbab";
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        System.out.println(freq(str, ch));
        freqAllChar(str);
        sc.close();
    }

    private static int freq(String str, char ch) {
        char[] arr = new char[255];
        for (int i = 0; i < str.length(); i++) {
            if (ch == str.charAt(i)) {
                arr[ch]++;
            }
        }
        return arr[ch];
    }

    private static void freqAllChar(String str) {
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (int i = 0; i < str.length(); i++) {
            int currentFreq = map.getOrDefault(str.charAt(i), 0) + 1;
            map.put(str.charAt(i), currentFreq);
        }
        System.out.println(map);
    }
}

package NaivePracticeAgain.Hashing;

import java.util.HashMap;
import java.util.Map;

public class IntHashing {
    public static void main(String[] args) {
        int[] nums = { 1, 2, 3, 4, 1, 2, 4, 7 };
        freqOfNumber(nums);
    }

    private static void freqOfNumber(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            int currentFreq = map.getOrDefault(num, 0) + 1;
            map.put(num, currentFreq);
        }
        System.out.println(map);
    }

}

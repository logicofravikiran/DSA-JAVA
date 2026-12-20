package NaivePracticeAgain.Hashing;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        int[] arr = { 1, 0, 2, 1, 4, 8, 7, 6, 7, 5 };
        System.out.println(longestConsecutive(arr));
    }

    private static int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        Set<Integer> set = new LinkedHashSet<>();
        for (int n : nums) {
            set.add(n);
        }
        int[] result = new int[set.size()];
        int index = 0;
        for (Integer i : set) {
            result[index] = i;
            index++;
        }

        int maxCount = Integer.MIN_VALUE;
        int count = 1;
        for (int i = 1; i < result.length; i++) {
            if (result[i] == result[i - 1] + 1) {
                count++;
            } else if (result[i] != result[i - 1] + 1) {
                count = 1;
            }
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }
}
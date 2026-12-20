package NaivePracticeAgain.Hashing;

import java.util.LinkedHashMap;
import java.util.Map;

public class CountSubarrsWithSumK {
    public static void main(String[] args) {
        int[] arr = { 1 };
        int k = 0;
        System.out.println(countSubarrayWithSumK(arr, k));
    }

    private static int countSubarrayWithSumK(int[] nums, int k) {

        int count = 0, index = 0;
        long sum = 0;
        Map<Long, Integer> map = new LinkedHashMap<>();

        for (int i : nums) {
            sum += i;
            map.put(sum, index);
            index++;
            System.out.println(map);
            System.out.println(map.containsKey(sum - k));
            System.out.println((sum - k));
            if (sum == k) {
                count++;
            } else if (map.containsKey(sum - k)) {
                count++;
            }
        }
        return count;
    }
}

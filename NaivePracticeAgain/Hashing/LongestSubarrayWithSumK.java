package NaivePracticeAgain.Hashing;

import java.util.Arrays;

public class LongestSubarrayWithSumK {
    public static void main(String[] args) {
        int[] arr = { 10, 5, 2, 7, 1, 9 };
        int k = 15;
        System.out.println(longestSubarrayWithSumK(arr, k));
    }

    private static int longestSubarrayWithSumK(int[] arr, int k) {
        int[] prefixSum = new int[arr.length];

        int sum = 0;
        int index = 0;
        for (int i : arr) {
            sum += i;
            prefixSum[index] = sum;
            index++;
        }
        System.out.println(Arrays.toString(prefixSum));
        return 0;
    }
}

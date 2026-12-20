package NaivePracticeAgain.Hashing;

import java.util.Arrays;
import java.util.Map;
import java.util.LinkedHashMap;

public class LongestSubarrayWithSumK {
    public static void main(String[] args) {
        int[] arr = { 2, 10, 4 };
        int k = 0;
        System.out.println(longestSubarrayWithSumK(arr, k));
        // System.out.println(bruteForce(arr, k));
        // System.out.println(betterApproach(arr, k));
    }

    private static int bruteForce(int[] arr, int k) {
        int sum = 0, length = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            sum = arr[i];
            for (int j = i + 1; j < arr.length; j++) {
                sum += arr[j];
                if (sum == k) {
                    length = Math.max(length, (j - i));
                    System.out.println("Lenght Updated :- " + length + " i:- " + i + " j:- " + j);
                }
            }
        }
        return length;
    }

    private static int betterApproach(int[] arr, int k) {

        int[] prefixSum = new int[arr.length];
        int sum = 0, index = 0;

        for (int i : arr) {
            sum += i;
            prefixSum[index] = sum;
            index++;
        }
        System.out.println(Arrays.toString(prefixSum));

        for (int i = 0; i < prefixSum.length; i++) {

        }
        return 0;
    }

    private static int longestSubarrayWithSumK(int[] arr, int k) {
        int maxLength = 0, sum = 0, index = 0;

        Map<Integer, Integer> map = new LinkedHashMap<>();
        // value , index
        for (int j : arr) {
            sum += j;
            map.putIfAbsent(sum, index);
            System.out.println(map);

            System.out.println(map.containsKey(sum - k));
            System.out.println(map.get(sum - k));

            if (sum == k) {
                maxLength = Math.max(maxLength, index + 1);
                System.out.println("MaxLength Updated:- " + maxLength);
            }

            else if (map.containsKey(sum - k)) {
                maxLength = Math.max(maxLength, index - map.get(sum - k));
                System.out.println("MaxLength Updated:- " + maxLength);
            }
            index++;
        }
        System.out.println(map);
        return maxLength;
    }
}
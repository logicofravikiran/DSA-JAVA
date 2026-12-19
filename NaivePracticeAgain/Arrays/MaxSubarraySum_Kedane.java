package NaivePracticeAgain.Arrays;

// public class MaxSubarraySum_Kedane {
//     public static void main(String[] args) {
//         int[] nums = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
//         System.out.println(maxSubArray(nums));
//     }

//     private static int maxSubArray(int[] nums) {
//         int maxSum = Integer.MIN_VALUE;

//         int count = 0;

//         for (int i = 0; i < nums.length; i++) {
//             int sum = nums[i];
//             for (int j = i + 1; j < nums.length; j++) {
//                 System.out.println(nums[i] + " to " + nums[j] + " :- " + sum);
//                 sum += nums[j];
//                 maxSum = Math.max(maxSum, sum);
//                 count++;
//             }
//         }
//         System.out.println("Count:- " + count);
//         return maxSum;
//     }

// }

import java.util.*;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;

        // A pair requires two different indices.
        if (n < 2) {
            return new int[0];
        }

        Map<Long, Integer> valueToIndex = new HashMap<>();

        for (int current = 0; current < n; current++) {
            long complement = (long) target - nums[current];

            /*
             * Check before insertion so the current
             * index cannot be paired with itself.
             */
            if (valueToIndex.containsKey(complement)) {
                return new int[] {
                        valueToIndex.get(complement),
                        current
                };
            }

            // Save this value for elements that appear later.
            valueToIndex.put((long) nums[current], current);
        }

        // No valid pair exists.
        return new int[0];
    }
}

public class MaxSubarraySum_Kedane {
    public static void main(String[] args) {
        int[] nums = { 2, 7, 11, 15 };
        int target = 9;

        Solution solution = new Solution();
        int[] answer = solution.twoSum(nums, target);

        for (int index : answer) {
            System.out.print(index + " ");
        }
    }
}
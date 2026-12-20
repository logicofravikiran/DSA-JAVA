package NaivePracticeAgain.Hashing;

import java.util.LinkedHashMap;
import java.util.Map;

public class CountSubarraysWithXorK {
    public static void main(String[] args) {
        int[] arr = { 4, 2, 2, 6, 4 };
        int k = 6;
        // System.out.println(countSubarraysWithXorK(arr, k));
        System.out.println(bruteForce(arr, k));

    }

    private static int countSubarraysWithXorK(int[] nums, int k) {
        int count = 0, index = 1;
        long sum = nums[0];
        Map<Long, Integer> map = new LinkedHashMap<>();
        map.put(sum, index);
        for (int i = 1; i < nums.length; i++) {
            System.out.println(map);
            System.out.println(map.containsKey(sum ^ k));
            System.out.println((sum - k));
            if (sum == k) {
                count++;
            } else if (map.containsKey(sum - k)) {
                count++;
            }
            sum = sum ^ nums[i];
            System.out.println("i:- " + nums[i] + " sum:- " + sum);
            map.put(sum, index);
            index++;
        }
        return count;
    }

    private static int bruteForce(int[] arr, int k) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            int sum = arr[i];
            if (sum == k) {
                count++;
            }
            for (int j = i + 1; j < arr.length; j++) {
                sum = sum ^ arr[j];
                System.out.println("i:- " + i + " j:-" + j + " Sum:- " + sum);
                if (sum == k) {
                    count++;
                    System.out.println("Count Updated:- " + count);
                }
            }
        }
        return count;
    }
}

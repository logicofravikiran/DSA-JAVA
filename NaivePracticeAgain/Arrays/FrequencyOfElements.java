package NaivePracticeAgain.Arrays;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class FrequencyOfElements {
    public static void main(String[] args) {
        int[] nums = { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4 };
        frequencyOfElements(nums);
        freqCountMap(nums);
    }

    private static void frequencyOfElements(int[] nums) {
        Set<Integer> set = new LinkedHashSet<>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        int[][] freq = new int[set.size()][2];

        int index = 0;
        for (Integer num : set) {
            freq[index][0] = num;
            index++;
        }

        for (int i = 0; i < freq.length; i++) {
            for (int j = 0; j < nums.length; j++) {
                if (freq[i][0] == nums[j]) {
                    freq[i][1]++;
                }
            }
        }
        for (int i = 0; i < freq.length; i++) {
            System.out.println(Arrays.toString(freq[i]));
        }
    }

    private static void freqCountMap(int[] arr) {
        Map<Integer, Integer> map = new LinkedHashMap<>();
        Set<Integer> set = new LinkedHashSet<>();

        for (int integer : arr) {
            set.add(integer);
        }

        for (Integer integer : set) {
            map.put(integer, 0);
        }

        for (int num : arr) {
            int freq = map.get(num);
            freq++;
            map.put(num, freq++);
        }
        System.out.println(map);
    }
}
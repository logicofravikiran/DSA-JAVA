package DSA250.Practice;

import java.util.*;

public class TwoSum {

    public static void main(String[] args) {
        int[] arr = { 3, 3 };
        int target = 6;
        System.out.println(Arrays.toString(twoSum(arr, target)));
    }

    static int[] twoSum(int[] arr, int target) {
        int[] result = new int[2];
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                System.out.println(i + " " + j);
                if (arr[i] == target - arr[j]) {
                    System.out.println("In if");
                    result[0] = i;
                    result[1] = j;
                    return result;
                }
            }
        }
        return result;
    }
}

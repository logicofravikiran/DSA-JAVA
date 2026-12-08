package DSA50.Array;

import java.util.*;

public class RemoveDuplicates {

    public static void main(String[] args) {
        int[] arr = { 4, 2, 4, 3, 2, 1 };
        System.out.println(Arrays.toString(removeDuplicates(arr)));
        System.out.println(Arrays.toString(myWayRemoveDuplicates(arr)));
    }

    private static int[] removeDuplicates(int[] arr) {
        Set<Integer> set = new LinkedHashSet<>();
        for (Integer num : arr) {
            set.add(num);
        }
        int[] result = new int[set.size()];
        int index = 0;
        for (Integer i : set) {
            result[index] = i;
            index++;
        }
        return result;
    }

    private static int[] myWayRemoveDuplicates(int[] arr) {

        int[][] freq = new int[2][];

        int counter = 0;

        for (int i = 0; i < arr.length; i++) {

        }
        return arr;
    }
}

package DSA50.Array;

import java.util.*;

public class ReverseArrayInPlace {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        System.out.println(Arrays.toString(reverseArrayInPlace(arr)));
    }

    private static int[] reverseArrayInPlace(int[] arr) {
        int n = arr.length - 1;
        int temp = 0;
        for (int i = 0; i <= arr.length / 2; i++) {
            temp = arr[i];
            arr[i] = arr[n - i];
            arr[n - i] = temp;

        }
        return arr;
    }
}

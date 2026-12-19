package NaivePracticeAgain.Arrays;

import java.util.Arrays;

public class RemoveDuplicatesFromArray {
    public static void main(String[] args) {
        int[] arr = { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4 };
        System.out.println(Arrays.toString(optimizedRemoveDuplicates(arr)));
    }

    private static int[] removeDuplicates(int[] arr) {
        Arrays.sort(arr);
        int[] isDuplicate = new int[arr.length];
        int len = arr.length;

        for (int i = 0; i < arr.length; i++) {

            if (isDuplicate[i] == 0) {

                for (int j = i + 1; j < arr.length; j++) {

                    if (arr[i] == arr[j] && i != j) {
                        isDuplicate[j] = -1;
                        len--;
                    }
                }
                isDuplicate[i] = 1;
            }
            System.out.println(Arrays.toString(isDuplicate));
        }
        int[] result = new int[len];
        int index = 0;
        for (int i = 0; i < isDuplicate.length; i++) {
            if (isDuplicate[i] != -1) {
                result[index] = arr[i];
                index++;
            }
        }
        return result;
    }

    // Input: nums = [0,0,1,1,1,2,2,3,3,4]
    // Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]

    // 0 0 1 1 1 2 2 3 3 4
    // 0 1 0 1 1 2 2 3 3 4
    // 0 1 2 1 1 0 2 3 3 4
    // 0 1 2 3 1 0 2 1 3 4
    // 0 1 2 3 4 0 2 1 3 1

    private static int[] optimizedRemoveDuplicates(int[] arr) {
        int l = 0;
        int r = 1;

        while (l < arr.length && r < arr.length) {
            if (arr[l] != arr[r] && l != r) {
                l++;
                int temp = arr[l];
                arr[l] = arr[r];
                arr[r] = temp;
            }
            r++;
            System.out.println(Arrays.toString(arr));
        }
        return arr;
    }
}

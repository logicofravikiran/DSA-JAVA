package DSA50.Array;

/*### 16. Find the missing number

An array contains distinct integers from `1` to `N`, but exactly one number is missing. Find that missing number.

Example: Input: `N = 5`, array = `[1, 2, 4, 5]` → Output: `3`

Edge cases: Missing first number, missing last number, `N = 1`. Consider integer overflow when using the sum formula. */

public class FindMissingNumber {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4 };
        int num = 5;
        System.out.println(missingNumber(arr, num));
    }

    private static int missingNumber(int[] arr, int num) {

        for (int i = 1; i < num; i++) {
            if (arr[i - 1] != i) {
                return i;
            }
        }
        return num;
    }
}

package NaivePracticeAgain.Arrays;

public class IsArraySorted {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 6, 5, 8 };
        System.out.println(isArraySorted(arr));
    }

    private static boolean isArraySorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }
}

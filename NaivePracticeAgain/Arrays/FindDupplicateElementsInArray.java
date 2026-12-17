package NaivePracticeAgain.Arrays;

public class FindDupplicateElementsInArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 1 };
        System.out.println(isDuplicateElement(arr));
    }

    private static boolean isDuplicateElement(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j] && i != j) {
                    return true;
                }
            }
        }
        return false;
    }
}

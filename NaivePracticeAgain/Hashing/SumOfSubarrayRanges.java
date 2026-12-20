package NaivePracticeAgain.Hashing;

public class SumOfSubarrayRanges {

    public static void main(String[] args) {
        int[] arr = { 4, -2, -3, 4, 1 };
        System.out.println(subArrayRanges(arr));
    }

    private static long subArrayRanges(int[] nums) {

        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
            for (int j = i; j < nums.length; j++) {
                max = Math.max(max, nums[j]);
                System.out.println("Max:- " + max);
                min = Math.min(min, nums[j]);
                System.out.println("Min:- " + min);
                sum += max - min;
                System.out.println("SUm:- " + sum);
            }
            System.out.println();
        }
        return sum;
    }
}

package NaivePracticeAgain.Arrays;

public class MoveZereosToEnd {
    public static void main(String[] args) {

    }

    public void moveZeroes(int[] nums) {
        int l = 0;
        int r = 1;
        boolean isStarted = false;
        while (l < nums.length && r < nums.length) {
            if (nums[l] == 0) {
                isStarted = true;
            } else if (nums[l] != 0) {
                l++;
                r = l + 1;
            }
            if (isStarted && nums[r] != 0) {
                int temp = nums[l];
                nums[l] = nums[r];
                nums[r] = temp;
                l++;
            }
            r++;
        }
    }
}

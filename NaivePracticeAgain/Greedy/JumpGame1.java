package NaivePracticeAgain.Greedy;

public class JumpGame1 {
    public static void main(String[] args) {
        int[] jumps = { 2, 3, 1, 0, 4 };
        System.out.println(jumpGame1(jumps));
    }

    private static boolean jumpGame1(int[] jumps) {
        int maxIndex = 0;
        for (int i = 0; i < jumps.length; i++) {
            if (i > maxIndex) {
                return false;
            }
            maxIndex = Math.max(maxIndex, i + jumps[i]);
            System.out.println(maxIndex);
        }
        return true;
    }
}

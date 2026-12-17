package NaivePracticeAgain.Arrays;

public class CalculatePower {
    public static void main(String[] args) {
        int num = 2;
        int pow = 5;
        System.out.println("8^5 - " + power(num, pow));
    }

    private static int power(int num, int pow) {
        int ans = 1;
        for (int i = 1; i <= pow; i++) {
            ans *= num;
        }
        return ans;
    }
}

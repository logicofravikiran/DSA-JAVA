package NaivePracticeAgain.Arrays;

public class StrongNumber {
    public static void main(String[] args) {
        int num = 145;
        // for (int i = 1; i < 100000; i++) {
        // if (isStrong(i)) {
        // System.out.println(i);
        // }
        // }
        System.out.println(isStrong(num));
    }

    private static boolean isStrong(int num) {
        int temp = num;

        int sum = 0;

        while (num > 0) {
            sum += calculateFactorial(num % 10);
            num /= 10;
        }
        if (temp == sum) {
            return true;
        }
        return false;
    }

    private static int calculateFactorial(int num) {
        int fact = 1;
        for (int i = 2; i <= num; i++) {
            fact *= i;
        }
        return fact;
    }
}

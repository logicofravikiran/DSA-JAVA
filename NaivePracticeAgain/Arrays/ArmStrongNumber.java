package NaivePracticeAgain.Arrays;

import java.util.Scanner;

public class ArmStrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number: -");
        int num = sc.nextInt();
        System.out.println(isArmStrong(num));
        // System.out.println(evenOdd(num));
        sc.close();
    }

    private static boolean isArmStrong(int num) {
        int temp = num, digits = 0, sum = 0, rem = 0;

        while (num > 0) {
            num /= 10;
            digits++;
        }
        num = temp;

        while (num > 0) {
            rem = num % 10;
            sum += Math.pow(rem, digits);
            num /= 10;
            // digits++;
        }
        if (temp == sum) {
            return true;
        }

        return false;
    }
}

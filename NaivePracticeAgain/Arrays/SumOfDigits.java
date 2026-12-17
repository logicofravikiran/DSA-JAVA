package NaivePracticeAgain.Arrays;

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number: -");
        int num = sc.nextInt();

        System.out.println(sumOfDigits(num));
        sc.close();
    }

    private static int sumOfDigits(int num) {
        int sum = 0;

        while (num > 0) {
            sum += (num % 10);
            num /= 10;
        }
        return sum;
    }
}

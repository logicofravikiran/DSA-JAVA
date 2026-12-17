package NaivePracticeAgain.Arrays;

import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number: -");
        int num = sc.nextInt();
        System.out.println(isPalindrome(num));
        // System.out.println(evenOdd(num));
        sc.close();
    }

    private static boolean isPalindrome(int num) {
        int temp = num, rev = 0;

        while (num > 0) {
            rev = rev * 10 + num % 10;
            num /= 10;
        }
        if (temp == rev) {
            return true;
        }
        return false;
    }
}

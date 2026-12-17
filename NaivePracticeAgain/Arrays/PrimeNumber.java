package NaivePracticeAgain.Arrays;

import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number: -");
        int num = sc.nextInt();
        System.out.println(isPrime(num));
        // System.out.println(evenOdd(num));
        sc.close();
    }

    private static boolean isPrime(int num) {
        if (num == 2) {
            return true;
        } else if (num % 2 == 0) {
            return false;
        }

        for (int i = 3; i < num / 2; i += 2) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}

package DSA50.Numbers;

import java.util.*;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number:- ");

        int num = sc.nextInt();

        System.out.println(isPrime(num) ? "Prime Number" : "Not a Prime Number");
        // System.out.println(isPrime(num));
        sc.close();
    }

    public static boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }

        if (num == 2) {
            return true;
        }

        if (num % 2 == 0) {
            return false;
        }

        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }
}

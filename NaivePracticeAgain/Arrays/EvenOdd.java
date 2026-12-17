package NaivePracticeAgain.Arrays;

import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number: -");
        int num = sc.nextInt();

        System.out.println(evenOdd(num));
        sc.close();
    }

    static String evenOdd(int num) {
        if (num % 2 == 0) {
            return "Even";
        }
        return "Odd";
    }
}

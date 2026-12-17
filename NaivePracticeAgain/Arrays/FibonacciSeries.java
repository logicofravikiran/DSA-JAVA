package NaivePracticeAgain.Arrays;

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number: -");
        int num = sc.nextInt();
        fiboSeries(num);
        // System.out.println(evenOdd(num));
        sc.close();
    }

    private static void fiboSeries(int num) {
        int a = 0;
        int b = 1;

        int c = a + b;
        for (int i = 0; i < num; i++) {
            System.out.println(a);
            a = b;
            b = c;
            c = a + b;
        }
    }
}

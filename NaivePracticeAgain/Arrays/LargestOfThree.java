package NaivePracticeAgain.Arrays;

import java.util.Scanner;

public class LargestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Numbers: -");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();

        System.out.println("Max:- " + largest(n1, n2, n3));
        sc.close();
    }

    private static int largest(int n1, int n2, int n3) {
        if (n1 == n2 || n1 == n3 || n2 == n3) {
            return -1;
        }
        int max = Math.max(n1, Math.max(n2, n3));
        return max;
    }
}

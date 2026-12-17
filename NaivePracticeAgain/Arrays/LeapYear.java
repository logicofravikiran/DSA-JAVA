package NaivePracticeAgain.Arrays;

import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Year: -");
        int year = sc.nextInt();
        System.out.println(year + " is a Leap Year" + "==> " + isLeapYear(year));
        // System.out.println(evenOdd(num));
        sc.close();
    }

    private static boolean isLeapYear(int year) {
        if (year % 4 == 0) {
            return true;
        }
        return false;
    }
}

package NaivePracticeAgain.Arrays;

import java.util.Scanner;

public class BinaryToDecimal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number: -");
        int num = sc.nextInt();
        System.out.println(binToDec(num));

        sc.close();
    }

    private static int binToDec(int num) {

        int decimal = 0;
        int power = 0;

        while (num > 0) {
            decimal += (num % 10) * Math.pow(2, power);
            num /= 10;
            power++;
        }
        return decimal;
    }
}

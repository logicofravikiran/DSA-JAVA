package NaivePracticeAgain.Arrays;

import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number: -");
        int num = sc.nextInt();
        System.out.println(decimalToBinary(num));
        sc.close();
    }

    private static String decimalToBinary(int decimal) {
        String str = "";
        while (decimal > 0) {
            str = (decimal % 2) + str;
            decimal /= 2;
        }
        return str;
    }
}

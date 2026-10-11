package DSA50.Numbers;

public class FactorialOfNumber {
    public static void main(String[] args) {
        int num = 5;
        System.out.println(factorial(num));
    }

    public static int factorial(int num) {
        int result = 1;
        for (int i = 2; i <= 5; i++) {
            result *= i;
        }
        return result;
    }
}

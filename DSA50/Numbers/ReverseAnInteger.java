package DSA50.Numbers;

public class ReverseAnInteger {
    public static void main(String[] args) {
        int num = 123456;
        System.out.println(reverseInteger(num));
    }

    static int reverseInteger(int num) {
        // int temp = num;
        int reverse = 0;
        while (num > 0) {
            int rem = num % 10;
            num /= 10;
            reverse = reverse * 10 + rem;
        }
        return reverse;
    }
}

package DSA50.Numbers;

public class ArmstrongNumber {
    public static void main(String[] args) {
        int num = 153;
        System.out.println(isArmstrongNumber(num));
    }

    static boolean isArmstrongNumber(int num) {
        int temp = num;

        int power = 0;
        while (num > 0) {
            power++;
            num /= 10;
        }
        // System.out.println(power);

        num = temp;
        int result = 0;

        while (num > 0) {

            int rem = num % 10;
            result += Math.pow(rem, power);
            num /= 10;
        }
        if (result == temp) {
            return true;
        }
        return false;
    }
}

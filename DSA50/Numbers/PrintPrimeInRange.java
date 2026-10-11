package DSA50.Numbers;

public class PrintPrimeInRange {
    public static void main(String[] args) {
        int l = 10;
        int r = 20;
        System.out.println("Prime Numbers In range " + l + " to " + r + ": ");
        for (int i = l; i <= r; i++) {
            if (isPrime(i)) {
                System.out.println(i);
            }
        }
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

package DSA50.Numbers;

public class FibonacciSequence {
    public static void main(String[] args) {
        int num = 10;
        printFiboSequence(num);
    }

    public static void printFiboSequence(int num) {
        int a = 0;
        int b = 1;
        int c = 1;

        for (int i = 0; i < 10; i++) {
            System.out.println(a);
            c = a + b;
            a = b;
            b = c;
        }
    }
}

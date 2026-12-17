package NaivePracticeAgain.Arrays;

import java.util.HashSet;
import java.util.Set;

public class PerfectNumber {
    public static void main(String[] args) {
        int num = 28;
        System.out.println(isPerfect(num));
    }

    public static boolean isPerfect(int num) {

        Set<Integer> set = new HashSet<>();

        int sum = 1;
        int temp = num;

        for (int i = 2; i <= num / 2; i++) {
            System.out.println("Num:- " + num + ": i:- " + i);
            if (num % i == 0) {
                set.add(i);
                set.add(num);
                // num /= i;
            }
        }

        for (Integer integer : set) {
            if (integer != temp) {

                sum += integer;
            }
        }

        System.out.println(sum);

        if (sum == temp) {
            return true;
        }
        System.out.println("set :- " + set);
        return false;
    }
}

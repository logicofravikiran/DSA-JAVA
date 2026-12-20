package NaivePracticeAgain.Greedy;

import java.util.HashMap;
import java.util.Map;

public class LemondaeExchange {
    public static void main(String[] args) {
        int[] bills = { 5, 5, 10, 20, 5, 5, 5, 5, 5, 5, 5, 5, 5, 10, 5, 5, 20, 5, 20, 5 };
        System.out.println(lemonadeChange(bills));
    }

    private static boolean lemonadeChange(int[] bills) {
        int balance = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(5, 0);
        map.put(10, 0);
        map.put(20, 0);

        for (int b : bills) {
            System.out.println("Bill:- " + b);
            if (b == 5) {
                map.put(5, map.getOrDefault(5, 0) + 1);
                balance += 5;
            } else if (b == 10) {
                if (balance < 5) {
                    return false;
                } else if (map.get(5) > 0) {
                    map.put(5, map.getOrDefault(5, 0) - 1);
                    balance += 5;
                    map.put(10, map.getOrDefault(10, 0) + 1);
                } else {
                    return false;
                }
            } else if (b == 20) {
                if (balance < 15) {
                    return false;
                } else if (map.get(5) > 0 && map.get(10) > 0) {
                    map.put(5, map.getOrDefault(5, 0) - 1);
                    map.put(10, map.getOrDefault(10, 0) - 1);
                    balance += 5;
                    map.put(20, map.getOrDefault(20, 0) + 1);
                } else if (map.get(5) >= 3) {
                    map.put(5, map.getOrDefault(5, 0) - 3);
                    map.put(20, map.getOrDefault(20, 0) + 1);
                    balance += 5;
                } else {
                    return false;
                }
            }
            System.out.println("Balance :- " + balance);
            System.out.println(map);
            System.out.println("---------------------------------");
            System.out.println();
        }
        return true;
    }
}

package Java_Concepts.StreamPractice;

import java.util.Arrays;
import java.util.stream.Stream;

public class SumOfEvenNumbers {

    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4, 5 };
        int sum = Arrays.stream(arr).filter(x -> x % 2 == 0).sum();
        System.out.println(sum);
        Integer[] arrr = { 1, 2, 3, 4, 5 };

        Stream<Integer> stream = Stream.of(arrr);

        stream.filter(x -> x % 2 == 0).mapToInt(x -> x).sum();
    }
}
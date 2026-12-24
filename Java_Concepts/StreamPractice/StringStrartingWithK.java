package Java_Concepts.StreamPractice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringStrartingWithK {
    public static void main(String[] args) {
        String[] s = { "Ravikiran", "Ajju", "Rohit", "Lucky", "Tejas" };
        Arrays.stream(s).filter(a -> a.charAt(0) == 'R').forEach(System.out::println);

        List<Integer> list = Stream.iterate(0, x -> x + 1).limit(100).collect(Collectors.toList());
        System.out.println(list);

        List<Integer> li = Stream.generate(() -> (int) Math.random()).limit(100).collect(Collectors.toList());

        System.out.println(li);
    }
}

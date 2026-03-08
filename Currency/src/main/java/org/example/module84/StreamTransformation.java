package org.example.module84;



import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class StreamTransformation {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
//hhhoowd


        int result = numbers.stream().
                filter(n-> n % 2 == 0).
                map(n -> n * 2).
                reduce(0, Integer::sum);
        System.out.println("Result: " + result);

        List<Integer> transformedList = numbers.stream().
                filter(n -> n % 2 == 0).
                map(n -> n * 2).
                collect(Collectors.toList());
        System.out.println("Transformed List: " + transformedList);
    }
}

package org.example.module83;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class NumberProcessor {
    public static void main(String[] args) {

        List<Integer> numbers = new ArrayList<>(Arrays.asList(10, 5, 8, 20, 15, 3, 12));

        System.out.println("Original list: " + numbers);


        numbers.removeIf(n -> n % 2 == 0);
        System.out.println("After removing even numbers: " + numbers);

        numbers.replaceAll(n -> n * 2);
        System.out.println("After doubling the values: " + numbers);


        AtomicInteger sum = new AtomicInteger(0);
        numbers.forEach(n -> sum.addAndGet(n));

        System.out.println("Total sum: " + sum.get());
    }
}
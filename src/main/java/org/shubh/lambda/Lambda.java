package com.shubh.models.lambda;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

public class Lambda {

    /**
     * Internal Working of Lambdas
     * Internally, Java lambdas are compiled into a private static/synthetic method + a dynamic call site (invokedynamic)
     * that at runtime creates a lightweight implementation of the functional interface using LambdaMetafactory.
     *
     * That’s why lambdas are faster and cleaner than anonymous inner classes.
     *
     *
     */

    public static void main(String[] args) {

        /*
        * Anonymous Class
        *The compiler generates a whole .class file (e.g., Main$1.class).
         More overhead (loading, memory).
        * */
        Runnable r = new Runnable() {
            @Override
            public void run() {
                System.out.println("Hello! Shubham");
            }
        };
        /*
        * Lambda
        * No new .class file.
            Uses invokedynamic to build the needed instance on the fly.
            More efficient in memory and startup time.
        * */
        Runnable r1 = () -> System.out.println("Hello, Lambda!");

        // new Thread(r1).start();
        // new Thread(r).start();

        /* Iterating List using Lambdas */
        List<String> list = Arrays.asList("Java", "Spring", "Lambda");
        list.forEach(item -> System.out.println(item + " "));

        /* Filtering list with Lambda */
        List<String> list1 = Arrays.asList("Java", "Javascript", "Python");
        List<String> filteredList = list.stream() // converts it into a stream
                .filter(s -> s.startsWith("J"))
                .collect(Collectors.toList()); // collects element into a list

        filteredList.forEach(System.out::println); // print filtered result

        /* Sorting List using Lambda */
        System.out.println("Sorting List using Lambda: ");
        List<String> list2 = Arrays.asList("Java", "kafka", "Lambda");
        list2.sort((s1, s2) -> s1.compareTo(s2));
        list.forEach(System.out::println);

        System.out.println("Lambda with Map Iteration: ");
        Map<String, Integer> map = new HashMap<>();
        map.put("Java", 8);
        map.put("Spring", 5);
        map.put("Lambda", 1);
        map.forEach((key, value) -> System.out.println(key + ": " + value));

        System.out.println("Creating Thread with Lambda: ");
        new Thread(() -> System.out.println("Thread  with Lambda!")).start();


        System.out.println("Lambda in Comparator: ");
        List<String> list3 = Arrays.asList("Java", "kafka", "Lambda");
        list3.sort(Comparator.comparingInt(String::length));
        list3.forEach(System.out::println);


        System.out.println("Unary Oprator");
        square();

        System.out.println("Binary Operator");
        multiply();

        System.out.println("Checking even number");
        checkingEvenNumber();

        System.out.println("Custom Sorting: ");
        customSorting();

        System.out.println("Uppercase Conversion:");
        upperCaseConversion();

        System.out.println("Stram reduce:");
        streamReduce();

        System.out.println("Lambda for Max Integer");
        maxInteger();

    }
    public  static void maxInteger() {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        int max = numbers.stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElse(Integer.MIN_VALUE);

        System.out.println("Max: "+ max);
    }

    public  static void streamReduce(){
        List<Integer>list =Arrays.asList(1,2,3,4,5);
        int sum = list.stream()
                .reduce(0,(a,b) -> a+b);
        System.out.println("Sum: "+sum);
    }

    public static void upperCaseConversion(){
        List<String> list = Arrays.asList("java", "spring", "lambda");
        List<String> upperList = list.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        upperList.forEach(System.out::println);
    }

    public static void customSorting(){
        List<String>list = Arrays.asList("Apple","Orange", "Pear");
        list.sort((s1,s2) -> s2.compareTo(s1));
        list.forEach(System.out::println);
    }

    public static void checkingEvenNumber(){
        Predicate<Integer>isEven = x -> x % 2 == 0;
        System.out.println(isEven.test(4));
        System.out.println(isEven.test(5));
    }

    public  static void square(){
        UnaryOperator<Integer>square = x -> x * x;
        System.out.println(square.apply(8));
    }

    public static void multiply(){
        BinaryOperator<Integer>multiply = (a,b) -> a * b;
        System.out.println(multiply.apply(2,3));
    }
}

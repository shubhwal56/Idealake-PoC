package com.shubh.models.lambda.stream;

import java.util.*;
import java.util.stream.Collectors;

public class StreamJava {

    public static void main(String[] args) {
        System.out.println("Stram reduce:");
        streamReduce();

        System.out.println("Stream Map:");
        streamMap();

        System.out.println("Stream Sorted:");
        streamSorted();

        System.out.println("Joining Strings:");
        joiningStrings();

        System.out.println("Stream collect to set");
        listToSet();

        System.out.println("Stream GroupinBy: ");
        streamGroupingBy();

        System.out.println("Stream limit");
        streamLimit();

        System.out.println("Stream Peek: ");
        streamPeek();

        System.out.println("Stream Skip:");
        streamSkip();
    }

    public  static void streamLimit() {
        List<String> list = Arrays.asList("Java", "Spring", "Lambda", "Spring");

        list.stream().limit(2)
                .forEach(System.out::println);
    }

    public static void streamSkip() {
        List<String> list = Arrays.asList("Java", "Spring", "Lambda", "Spring");

        list.stream().skip(2)
                .forEach(System.out::println);
    }

    public static void streamPeek() {
        List<String> list = Arrays.asList("Java", "Spring", "Lambda", "Spring");

        list.stream().peek(System.out::println)
                .collect(Collectors.toList());
    }

    public static void streamGroupingBy(){
        List<String> list = Arrays.asList("Java", "Spring", "Lambda", "Spring");

        Map<String, Long> frequency = list.stream()
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
        frequency.forEach((k,v) -> System.out.println(k + ": " + v));
    }

    public static void listToSet(){
        List<String> list = Arrays.asList("Java", "Spring", "Lambda", "Spring");

        Set<String> set = list.stream()
                .collect(Collectors.toSet());
        set.forEach(System.out::println);
    }

    public  static void joiningStrings() {
        List<String>list = Arrays.asList("Apple","Orange", "Pear");
        String joined = list.stream()
                .collect(Collectors.joining(", "));
        System.out.println(joined); // Apple, Orange, Pear

        list.stream()
                .mapToInt(String::length)
                .forEach(System.out::print); // 5 6 4

        System.out.println();
    }

    public  static void streamSorted() {
        List<String> list = Arrays.asList("Banana", "Pear", "Grapes");

        list.stream()
                .sorted()
                .forEach(System.out::println);

        Optional<String> first =list.stream()
                .findFirst();
        first.ifPresent(System.out::println);
    }

    public  static void streamReduce(){
        List<Integer> list = Arrays.asList(1,2,3,4,5);
        int sum = list.stream()
                .reduce(0,(a,b) -> a+b);
        System.out.println("Sum: "+sum);
    }

    public static void streamFilter() {
        List<Integer> list = Arrays.asList(1,2,3,4,5);
        List<Integer> evenNumbers = list.stream()
                .filter(n -> n%2 == 0)
                .collect(Collectors.toList());
        evenNumbers.forEach(System.out::println);
    }

    public static void streamMap() {
        List<String> list = Arrays.asList("Java","Spring","Lambda");

        list.stream()
                .map(String::toLowerCase)
                .forEach(System.out::println);
    }

}

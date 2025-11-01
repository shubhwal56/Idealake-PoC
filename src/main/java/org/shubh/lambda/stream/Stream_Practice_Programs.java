package com.shubh.models.lambda.stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Stream_Practice_Programs {

    public static void main(String[] args) {
        List<Integer> numbers= Arrays.asList(1,2,3,4,5,12,45,19,23,55);

        List<String> fruits = Arrays.asList("Mango","Orange","Pear","Pinapple");
        /* Separate odd and even numbers*/
        odd_even_numbers(numbers);

        /* Frequency of each character in a String */
        System.out.println("Frequency of each character in a String");
        lengthOfString(fruits);

        System.out.println("Sort the list in reverse order.");
        listInReverseOrder(fruits);

        System.out.println("mergeTwoUnsortedArray");
        mergeTwoUnsortedArray();


    }

    public static void listInReverseOrder(List<String> fruits) {

        fruits.stream()
                        .sorted(Comparator.reverseOrder())
                        .forEach(System.out::println);

    }

    public static void mergeTwoUnsortedArray(){
        int[] arr1 = {1,43, 54,12 ,1};
        int[] arr2 = {90,33,56,12,34,3};

        int[] newArray = IntStream
                .concat(Arrays.stream(arr1),Arrays.stream(arr2))
                .sorted()
                .distinct()
                .toArray();

        for (int i=0;i<newArray.length; i++)
            System.out.print(newArray[i]+" ");

        System.out.println();
    }

    public static void lengthOfString(List<String>fruits){

        Map<String, Long> newBasket = fruits.stream()
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
        newBasket.forEach((k,v) -> System.out.println(k + ": " + v));
    }

    public static void odd_even_numbers(List<Integer>numbers){

        Map<Boolean, List<Integer>> evenNumbers = numbers.stream()
                .collect(Collectors.partitioningBy(i -> i%2==0));

        System.out.println(evenNumbers);
    }
}

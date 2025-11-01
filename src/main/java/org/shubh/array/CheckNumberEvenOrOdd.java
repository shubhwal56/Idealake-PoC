package com.shubh.models.array;

import java.util.AbstractMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Stream;

public class CheckNumberEvenOrOdd {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = scanner.nextInt();
        System.out.println();
        if(num>0) {
            if (num % 2 == 0) {
                System.out.println("Number is even");
            } else {
                System.out.println("Number is odd");
            }
        } else if (num == 0) {
            System.out.println("Number is zero.");
        } else{
            System.out.println("Number is negative");
        }

        Stream.of(
                new AbstractMap.SimpleEntry<>(num==0, "Number is zero"),
                new AbstractMap.SimpleEntry<>((num > 0 && num % 2 == 0),"Number is even"),
                new AbstractMap.SimpleEntry<>((num > 0 && num % 2 != 0),"Number is Odd"),
                new AbstractMap.SimpleEntry<>(num<0, "Number is negative")
        )
                .filter(Map.Entry::getKey)
                .map(Map.Entry::getValue)
                .findFirst()
                .ifPresent(System.out::println);
    }
}

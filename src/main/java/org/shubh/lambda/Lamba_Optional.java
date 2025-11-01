package com.shubh.models.lambda;

import javax.swing.text.html.Option;
import java.util.Optional;

public class Lamba_Optional {

    public static void main(String[] args) {

        String value = "Java";
        if (value != null) {
            System.out.println("Value is Present: " + value);
        }

        // Using Optional ->
        // Optional is a container class introduced in Java 8
        // avoid explicit null check
        Optional<String> optional = Optional.of("Java");
        optional.ifPresent(s -> System.out.println("Value is present: " + s));
            }
}

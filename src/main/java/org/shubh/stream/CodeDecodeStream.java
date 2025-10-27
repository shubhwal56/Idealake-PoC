package org.shubh.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/*
 * Operations:
 * Intermediate
 * terminal
 * Collectors
 */
public class CodeDecodeStream {

    public static void main(String[] args) {
        
        /* Intermediate Operations */
        /* filter -> fetch all nos from list htat are grater than 5*/
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Integer> result = numbers.stream()
                                        .filter(n -> n > 5)
                                        .collect(Collectors.toList());
                                        
        for(int n:result)
            System.out.print(n+" ");
        
        System.out.println();

        /* Map -> Transform a list of strings into a list of their uppercase versions. */
        List<String> words = Arrays.asList("apple","banana","orange","cherry");
        List<String> result1 = words.stream()
                                    .map(String::toUpperCase)
                                    .collect(Collectors.toList());

        for(String n:result1)
            System.out.print(n+" ");
    }
    
}

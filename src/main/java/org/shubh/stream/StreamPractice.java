package org.shubh.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamPractice {
    

    public static void main(String[] args) {
        
        List<Integer> nums = Arrays.asList(4,5,17,8,9);
        
        nums.stream()
            .sorted()
            .map(n->n*2)
            .forEach(n->System.out.print(n + " ")); // 8 10 34 16 18 
        
        System.out.println();

        nums.stream()
            .filter(n -> n%2==1)
            .sorted()
            .map(n->n*2)
            .forEach(n->System.out.print(n + " "));

        System.out.println();

        Stream<Integer> data = nums.stream();
        Stream<Integer> mappedData = data.map(n -> n*2);
        mappedData.forEach(n->System.out.print(n + " ")); // 8 10 34 16 18 

        // for(int n : nums)
        // {
        //     System.out.print(n*2 + " "); // 8 10 34 16 18 
        // }

        // long count = data.count();
        // System.out.println(count); // 5

        // Stream<Integer> sortedData = data.sorted();
        // sortedData.forEach(n->System.out.print(n+ " ")); // 4 5 8 9 17 

        // data.forEach(n->System.out.println(n)); // stream is already comnsume at count
        // data.forEach(n->System.out.println(n)); CTE Once u use stream we can't reuse it.


        /** Predicates */

    }
}

package com.shubh.models.array;

public class SwapTwoNumbers {

    public static void main(String[] args) {
        int a = 12;
        int b = 23;

        /* Using temporary variable */
        int temp = a;
        a = b;
        b = temp;

        System.out.println(a); //23
        System.out.println(b);//12

        /* Without Using temporary variable */
        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println(a); //12
        System.out.println(b);//23
    }
}

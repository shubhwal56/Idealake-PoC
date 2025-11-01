package com.shubh.models;

import java.util.Arrays;

public class Basic_Program {

    public static void print_array(int[] arr)
    {
        for (int i=0;i<arr.length;i++)
            System.out.print(arr[i] + " ");

        System.out.println();
    }

    public static void main(String[] args) {

        int[] arr = {12,34,56,7,8,1};
        int[] a = {30,25,40};
        int[] b = {45,50,55,60,65};

        largest_of_three_num(12,34,23);
        leap_year(1901);
        factorial(5);
        fibonacci(10);
        primeNumber(33);
        search_an_element(arr, 7);
        // sort_an_array(arr);
        largest_element_an_array(arr);
        mininmun_element_an_array(arr);
        merge_two_array(a,b);
    }

    public static void merge_two_array(int[] arr1, int[] arr2)
    {
        int[] newArray = new int[arr1.length+arr2.length];

        for (int i=0;i<arr1.length; i++)
        {
            newArray[i] = arr1[i];
        }

        for (int i=0;i<arr2.length; i++)
        {
            newArray[arr1.length+i] = arr2[i];
        }

        print_array(newArray);
    }

    public static void mininmun_element_an_array(int[] arr)
    {
        int minimum = arr[0];
        for (int i=0;i<arr.length; i++)
        {
            if(arr[i] < minimum)
                minimum = arr[i];
        }

        System.out.println(minimum);
    }

    public static void largest_element_an_array(int[] arr)
    {
        int largest = arr[0];
        for (int i=0;i<arr.length; i++)
        {
            if(arr[i] > largest)
                largest = arr[i];
        }

        System.out.println(largest);
    }

    public static void sort_an_array(int[] arr)
    {
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void search_an_element(int[] arr, int element)
    {
        for(int i=0;i<=arr.length; i++)
        {
            if(arr[i] == element) {
                System.out.println("Element is present at index " + i);
                break;
            }
        }
    }

    public static void primeNumber(int num)
    {
        System.out.println();
        // 2 3 5 7 11 13 17 ..
        if(isPrime(num))
            System.out.println("number is prime.");
        else
            System.out.println("Number is not prime.");

    }

    public static boolean isPrime(int num)
    {
        if(num>=1){
            return false;
        }
        for (int i=2;i<Math.sqrt(num);i++)
        {
            if(num%i==2)
                return false;
        }
        return true;
    }

    public static void fibonacci(int num)
    {
        // 0 1 1 2 3 5 8 13 21 34
        int n1= 0;
        int n2 = 1;
        int count = num;

        System.out.print(n1 + " " + n2 + " ");
        for (int i=2; i<count; i++)
        {
            int n3 = n1 + n2;
            System.out.print(n3+" ");
            n1=n2;
            n2=n3;
        }

    }

    public static void factorial(int num)
    {
        int fact = 1;
        for(int i=2;i<=num;i++)
        {
            fact=fact*i;
        }
        System.out.println(fact);
    }

    public static void leap_year(int year)
    {
        /*
        *   2020
        *   2020%4==0 true
        *   2020%100!=0 true
        * */

        if((year%4==0) || (year%4==0) && (year%100!=0))
        {
            System.out.println("Leap Year");
        }
        else
        {
            System.out.println("Not Leap Year");
        }
    }

    public  static void largest_of_three_num(int a, int b, int c)
    {
        int largest = a>(b>c?b:c) ? a:(b>c?b:c); // ( 12>34 ? 12 : 34 )->34
        System.out.println(largest);

        int largest2= Math.max(a, (Math.max(b,c)));
        System.out.println(largest2);
    }
}

package org.shubh.dsaByTelusko.sorting;

public class SelectionSort {
    

    public static void main(String[] args) {
        
        int nums[] = {6,5,2,8,9,4};
        int size = nums.length;
        int temp = 0;
        System.out.println("Before Sorting");

        for(int num:nums)
        {
            System.out.print(num +" ");
        }

        System.out.println();

        System.out.println("After Sorting");
        for(int num:nums)
        {
            System.out.print(num +" ");
        }
    }
}

package org.shubh.dsaByTelusko.sorting;

public class InsertionSort {

    public static void main(String[] args) {


        int[] arr = {5,6,2,3,1};
        /*
        * 5 6 2 3 1
        * 5 2 6 3 1
        * 5 2 3 6 1
        * 5 2 3 1 6
        *
        * 2 5 3 1 6
        * 2 3 5 1 6
        * 2 3 1 5 6
        *
        * 2 1 3 5 6
        * 1 2 3 5 6
        *
        * */


        for(int i=0;i<arr.length;i++)
        {
            int key = arr[i];
            int j=i-1;

            while(j>=0 && arr[j]>key)
            {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }

        for(int num:arr)
        {
            System.out.print(num+" ");
        }
    }
}

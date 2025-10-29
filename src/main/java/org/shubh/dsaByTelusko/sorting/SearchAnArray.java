package org.shubh.dsaByTelusko.sorting;

public class SearchAnArray {

    public static int binarySearch(int[] arr, int target) 
    {
        int steps = 0;
        int left = 0;
        int right = arr.length-1;

        while(left<=right)
        {
            steps++;
            int mid = (left + right) / 2;
            if(arr[mid] == target){
                System.out.println("no.of steps: "+steps);
                return mid;
            }
            else if(arr[mid] < target)
                left = mid + 1;
            else
                right = mid - 1;
        }

        return -1;
    }

    public static int binarySearchUsingRecursion(int[] arr, int target, int left, int right) 
    {
        if(left <= right){
            int mid = (left + right) / 2;
            if(arr[mid] == target){
                return mid;
            }
            else if(arr[mid] < target)
                return binarySearchUsingRecursion(arr, target, mid+1, right);
            else
                return binarySearchUsingRecursion(arr, target, left, mid-1);
        }
        
        return -1;
    }

    public static int linearSearch(int[] arr, int target)
    {
         int steps=0;
         int length = arr.length;

         for(int i=0;i<length;i++)
         {
            steps++;
            if(arr[i]==target){
                System.out.println("no.of steps: "+steps);
                return i;
            }
         }

         return -1;
    }

    public static void main(String[] args) {
        
        int[] arr = {5,7,9,12,17};
        int target = 12;

        int lSearch = linearSearch(arr, target);
        int bSearch = binarySearch(arr, target);
        int binarySearchUsingRecursion = binarySearchUsingRecursion(arr,target,0,arr.length-1);

        System.out.println(lSearch);
        System.out.println(bSearch);
        System.out.println(binarySearchUsingRecursion);
    }
    
}

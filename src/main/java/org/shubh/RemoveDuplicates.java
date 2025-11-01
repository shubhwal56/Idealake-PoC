package com.shubh.models;

public class RemoveDuplicates {

    public boolean twoSum(int[] nums, int target) {
        int sum=0;
        int i = 0;
        int left = 0;
        int right = nums.length - 1;

        while(left < right){
            if((nums[left] + nums[right]) == target){
                return true;
            }
            else if((nums[left] + nums[right]) < target){
                left++;
            }
            else{
                right--;
            }
        }

        return false;
    }

    public int removeElements(int[] nums, int element){
        int pointer = 0;

        for (int i=0;i<nums.length; i++) {
            if(nums[i]!=element){
                nums[pointer++] = nums[i];
            }

        }
        return pointer;
    }

    public int remvoveElementsLeetCode(int[] nums){
        int pointer = 0;
        int n = nums.length;

        for (int i=0; i<n-1 ;i++)
        {
            for (int j=1;j<n; j++)
            {
                if(nums[i] == nums[j]);
            }

        }


        return pointer;
    }

    public static void main(String[] args) {

        int[] nums = {1,1,2, 1, 7};
        RemoveDuplicates removeDuplicates = new RemoveDuplicates();
        boolean ans = removeDuplicates.twoSum(nums, 15);

        System.out.println(ans);
        System.out.println(removeDuplicates.removeElements(nums, 1));

        int[] arr = {0,0,1,1,1,2,2,3,3,4};

    }
}

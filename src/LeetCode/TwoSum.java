package LeetCode;

/*  Problem statement: Given an array of integers num and an integer target,
                       return indices of the two numbers such that they add up to target.  */

import java.util.Arrays;

public class TwoSum {

    public static int[] twoSum(int[] num, int target){
        int length = num.length;
        for (int i = 0; i < length; i++) {
            for (int j = i+1; j < length; j++) {
                if(num[i] + num[j] == target){
                    return new int[] {i,j};
                }
            }
        }
        // If no valid pair is found, return an empty array instead of null
        return new int[] {};
    }

    public static void main(String[] args) {
         int[] arr = {5,3,2,8,10,5};
         int[] returnedArray = twoSum(arr, 10);
         System.out.println(Arrays.toString(returnedArray));
    }
}

package LeetCode;

import java.util.Arrays;

public class Sum_Of_1D_Array {

    public static int[] runningSum(int[] nums) {

        int[] arr = new int[nums.length];
        arr[0] = nums[0];

        for(int i=1; i < nums.length; i++){
            arr[i] = arr[i-1] + nums[i];
        }
        return arr;
    }


    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};
        System.out.println(Arrays.toString(runningSum(nums)));
    }
}

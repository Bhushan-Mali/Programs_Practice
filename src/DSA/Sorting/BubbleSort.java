package DSA.Sorting;

public class BubbleSort {
    public static void main(String[] args) {

        int[] nums = {8, 5, 9, 3, 1, 4};
        int temp = 0;

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length - 1; j++) {
                if(nums[j] > nums[j+1]){
                    temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                }
            }
        }

        for(int value : nums){
            System.out.print(value+" ");
        }
    }
}

package TeluscoDSA;

public class BubbleSort {
    public static void main(String[] args) {

        int[] nums = {5, 3, 8, 4, 7, 1};
        int temp = 0;

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length - 1; j++) {
                //If the current element (nums[j]) is greater than the next element (nums[j+1]),then swap them.
                if (nums[j] > nums[j+1]){
                    //swap numbers
                    temp = nums[j]; // Store the greater number in temp
                    nums[j] = nums[j+1];    // Move the smaller number to the left
                    nums[j+1] = temp;   // Place the larger number to the right
                }
            }
        }

        System.out.println("After bubble sorting");
        for(int value : nums){
            System.out.print(value+" ");
        }
    }
}

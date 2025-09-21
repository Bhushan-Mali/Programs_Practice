package CodingSession.Day1;

/*  Problem statement: Given an array of integers nums and an integer target,
                       return indices of the two numbers such that they add up to target.  */
public class PairSum {
    public static void main(String[] args) {

        int[] nums = {2,5,4,3,9,1,2,5,8,6};
        int target = 10;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i+1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target){
                    System.out.println("Pair: "+ "("+nums[i]+", "+ nums[j]+")");
                }
            }
        }
    }
}

package CodingSession.Day7.Array;

import java.util.Arrays;

public class MinimumElement {


    public static void findMinimumNumber(int[] arr) {
        int minimumNumber = Arrays.stream(arr).min().orElse(-1);
        System.out.println("Minimum number is: "+minimumNumber);
    }


    public static void main(String[] args) {
        int[] numArr = {1,2,3,4,5,6,7,8,9};
        findMinimumNumber(numArr);
    }
}

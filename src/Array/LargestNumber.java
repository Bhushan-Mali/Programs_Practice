package Array;

import java.util.Arrays;

public class LargestNumber {
    public static void main(String[] args) {

        int[] numbers = {3, 5, 7, 2, 8, 1};

        //define largestNumber variable and assign first element to it
        int largestNumber = numbers[0];

        //loop through array
        for (int i=1; i<numbers.length; i++){

            //compare elements from array to the largest number
            if (numbers[i] > largestNumber){

                //update the value of largest number variable
                largestNumber = numbers[i];
            }
        }

        //print largest number
        System.out.println("Largest number of array is : " + largestNumber);



    }
}

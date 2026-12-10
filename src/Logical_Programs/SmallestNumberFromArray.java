package Logical_Programs;

import java.lang.reflect.Array;
import java.util.Arrays;

public class SmallestNumberFromArray {

    public static void main(String[] args) {

        int[] arr = {10,20,5,40,3};

        int smallestNumber = arr[0];
        for (int num: arr) {
            if (num < smallestNumber) {
                smallestNumber = num;
            }
        }
        System.out.println("Smallest number from array is " + smallestNumber);
    }
}

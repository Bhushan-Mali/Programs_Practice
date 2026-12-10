package Logical_Programs;

import java.util.Arrays;

public class MoveAllZerosToRight {

    public static void main(String[] args) {

        int[] arr = {0,1,3,0,12};

        int index = 0;

        for (int num: arr) {
            if (num != 0) {
                arr[index] = num;
                index++;
            }
        }

        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }

        System.out.println(Arrays.toString(arr));
    }
}

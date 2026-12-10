package Interview_Technical_Round;

import java.util.Arrays;

public class MoveAllZerosToRight {

//    Remember these two variables:
//            - i — checks each element of the original array.
//            - index — tracks where the next non-zero element should be placed.

    public static void moveAllZerosToRight() {
        int[] num = {0,1,3,0,12};
        int index = 0;

        for (int i = 0; i < num.length; i++) {
            // The condition is arr[i] != 0. If the element is non-zero, we copy it to arr[index] and increment index.
            if (num[i] != 0) {          // [0,false], [1,true], [2,true], [3,false], [4,true]
                num[index] = num[i];    // [0,1], [1,3], [2,12]
                index++;                // 0, 1, 2, 3
            }
        }

        while (index < num.length) {    // [3,true] [4,true], [5,false]
            num[index] = 0;             // [3,0], [4,0]
            index++;                    // 4, 5
        }

        System.out.println(Arrays.toString(num));
    }

    public static void main(String[] args) {
        MoveAllZerosToRight.moveAllZerosToRight();
    }
}

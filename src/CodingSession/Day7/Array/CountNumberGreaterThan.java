package CodingSession.Day7.Array;

import java.util.Arrays;

public class CountNumberGreaterThan {

    public static void countNumberOnCondition(int[] arr, int userInput){
        int count = (int) Arrays.stream(arr)
                .filter(num -> num > userInput)
                .count();
        System.out.println("Count of elements greater than 5 is: "+count);
    }

//    public static void countNumberOnCondition(int[] arr){
//        Arrays.stream(arr)
//                .filter(num -> num > 5)
//                .forEach(element -> System.out.print(element+" "));
//    }

    public static void main(String[] args) {
        int[] numArr = {1,2,3,4,5,6,7,8,9};
        countNumberOnCondition(numArr, 3);
    }
}

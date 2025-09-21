package CodingSession.Day5.Array;

import java.util.Arrays;
import java.util.List;

public class EvenNumbers {


    public static void findEvenNumbers(int[] arr){
        List<Integer> evenNumbers = Arrays.stream(arr)
                .filter(number -> number % 2 == 0)
                .boxed()
                .toList();
        evenNumbers.forEach(System.out::println);
    }


    public static void main(String[] args) {
        int[] numArr = {1,2,3,4,5,6,7,8,9,10};
        findEvenNumbers(numArr);
    }
}

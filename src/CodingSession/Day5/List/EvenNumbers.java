package CodingSession.Day5.List;

import java.util.Arrays;
import java.util.List;

public class EvenNumbers {


    public static void findEvenNumbers(List<Integer> numList){
        List<Integer> evenNumbers = numList.stream()
                .filter(number -> number % 2 == 0)
                .toList();
        System.out.println("Even numbers from list:");
        evenNumbers.forEach(System.out::println);
    }


    public static void main(String[] args) {
        List<Integer> listInt = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        findEvenNumbers(listInt);
    }
}

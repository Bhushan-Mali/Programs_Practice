package CodingSession.Day6.List;

import java.util.Arrays;
import java.util.List;

public class EvenNumbers {


    public static void findEven(List<Integer> numList){
        List<Integer> evenNumbers = numList.stream()
                .filter(num -> num % 2 == 0)
                .toList();
        evenNumbers.forEach(System.out::println);
    }



    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        findEven(list);
    }
}

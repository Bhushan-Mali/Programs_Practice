package CodingSession.Day6.List;

import java.util.Arrays;
import java.util.List;

public class OddNumbers {


    public static void findOdd(List<Integer> numList){
        List<Integer> oddNumbers = numList.stream()
                .filter(num -> num % 2 != 0)
                .toList();
        oddNumbers.forEach(System.out::println);
    }


    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        findOdd(list);
    }
}

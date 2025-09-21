package CodingSession.Day5.List;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SecondHighestNumber {


    public static void findSecondHighest(List<Integer> numList){
        int secondHighest = numList.stream()
                .sorted(Collections.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow();
        System.out.println("Second Highest number is: "+secondHighest);
    }


    public static void main(String[] args) {
        List<Integer> listInt = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        findSecondHighest(listInt);
    }
}

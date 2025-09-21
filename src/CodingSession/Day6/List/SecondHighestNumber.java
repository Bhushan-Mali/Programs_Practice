package CodingSession.Day6.List;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SecondHighestNumber {


    public static void findSecondHighestNumber(List<Integer> numList){
        int secondHighestNumber = numList.stream()
                .distinct()
                .sorted(Collections.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow();
        System.out.println("Second Highest Number is: "+secondHighestNumber);
    }

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        findSecondHighestNumber(list);
    }
}

package CodingSession.Day7.List;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SecondHighestNumber {
    public static void main(String[] args) {

        List<Integer> numList = Arrays.asList(5,3,5,6,8,3,7,10);

        int secondHighestNumber = numList.stream()
                .distinct()
                .sorted(Collections.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow();

        System.out.println("Second highest number in list is : "+secondHighestNumber);
    }
}

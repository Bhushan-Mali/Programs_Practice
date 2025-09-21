package CodingSession.Day2;

import java.util.Arrays;
import java.util.stream.Stream;

public class FilterElements {
    public static void main(String[] args) {

        int[] numbers = {2,5,3,4,6,3,7,8,6,9};

        //extract Even Numbers from array using stream api
        int[] evenNumbers = Arrays.stream(numbers)
                .filter(even -> even % 2 == 0)
                .toArray();
        //System.out.println(Arrays.toString(evenNumbers));
        for(int num : evenNumbers){
            System.out.println(num);
        }

        System.out.println("----------------------------");

        //extract Odd Numbers from array using stream api
        int[] oddNumbers = Arrays.stream(numbers)
                .filter(odd -> odd % 2 != 0)
                .toArray();

        for(int odd : oddNumbers){
            System.out.println(odd);
        }
    }
}

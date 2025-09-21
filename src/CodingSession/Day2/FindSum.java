package CodingSession.Day2;

import java.util.Arrays;

/* find sum of elements using stream api */
public class FindSum {
    public static void main(String[] args) {

        int[] number = {10,2,5,6,8,3};

        int sum = Arrays.stream(number)
                .sum();

        System.out.println("Sum of all elements in array is: " + sum);
    }
}

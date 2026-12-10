package CodingSession.StreamArray9Dec26;

import java.util.Arrays;

// count odd numbers
public class countOddNumbers {
    public static void main(String[] args) {

        int[] arr = {50, 30, 10, 40, 20};

        double count = Arrays.stream(arr)
                .filter(odd -> odd % 2 == 0)
                .count();

        System.out.println(count);
    }

}

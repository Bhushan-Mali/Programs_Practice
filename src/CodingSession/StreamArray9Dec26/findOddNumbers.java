package CodingSession.StreamArray9Dec26;

import java.util.Arrays;

public class findOddNumbers {

    public static void main(String[] args) {

        int[] arr = {10, 55, 22, 68, 40, 68, 33};

        int[] oddNumbers = Arrays.stream(arr)
                .filter(odd -> odd % 2 != 0)
                .toArray();

        System.out.println(Arrays.toString(oddNumbers));
    }
}

package CodingSession.Day2;

import java.util.Arrays;

public class FIndMinNumber {
    public static void main(String[] args) {

        int[] number = {10,20,5,30,40,50};

        int minNumber = Arrays.stream(number).min().orElseThrow();
        System.out.println("Min number from array is: "+minNumber);

    }
}

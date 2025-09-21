package CodingSession.Day2;

import java.util.Arrays;

public class CalculateSquareRoot {
    public static void main(String[] args) {

        int[] numbers = {1,2,3,4,5,6,7,8,9,10};

        int[] squareRoots = Arrays.stream(numbers)
                .map(squareRoot -> squareRoot * squareRoot)
                .toArray();

        for(int result : squareRoots){
            System.out.println(result);
        }
    }
}

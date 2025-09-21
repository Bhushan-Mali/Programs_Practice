package CodingSession.Day2;

import java.util.Arrays;

public class CalculateCubeRoot {
    public static void main(String[] args) {

        int[] numbers = {1,2,3,4,5,6,7,8,9,10};

        int[] cubeRoots = Arrays.stream(numbers)
                .map(cubeRoot -> cubeRoot * cubeRoot * cubeRoot)
                .toArray();

        for(int result : cubeRoots){
            System.out.println(result);
        }
    }
}

package CodingSession.Day1;

import java.util.ArrayList;

public class EvenOddArray {
    public static void main(String[] args) {

        ArrayList<Integer> evenNumbers = new ArrayList<>();
        ArrayList<Integer> oddNumbers = new ArrayList<>();

        int[] numbers = {2,5,4,3,9,1,2};

        for(int num : numbers){
            if(num % 2 == 0){
                evenNumbers.add(num);
            } else {
                oddNumbers.add(num);
            }
        }

        System.out.println("Even numbers: " + evenNumbers);
        System.out.println("Odd numbers: " + oddNumbers);
    }
}

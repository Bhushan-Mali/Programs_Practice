package CodingSession.Day3;

import java.util.Arrays;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] numbers = {10,15,10,20,5,30,20,40,50,25};

        int[] duplicates = Arrays.stream(numbers)
                .distinct()
                .toArray();

        System.out.println("Array after removing Duplicate elements");
        for(int values : duplicates){
            System.out.println(values);
        }
    }
}

package CodingSession.Day2;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class SortArray {
    public static void main(String[] args) {

        int[] numbers = {5,8,6,1,4,7,3,10,2,9};

        //sort array in Ascending order
        int[] ascendingOrder = Arrays.stream(numbers)
                .sorted()
                .toArray();

        for(int elements : ascendingOrder){
            System.out.println(elements);
        }

        System.out.println("---------------------------------");

        //sort array in descending order
        int[] descendingOrder = Arrays.stream(numbers)
                .boxed()    //returns Stream of elements, each boxed to Integer
                .sorted(Comparator.reverseOrder())  //sort in descending order
                //.sorted(Collections.reverseOrder())  //sort in descending order
                .mapToInt(Integer::intValue)    //convert back to int
                .toArray(); //collect into array

        for(int elements : descendingOrder){
            System.out.println(elements);
        }
    }
}

package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindSmallestNumber {
    public static void main(String[] args) {

        // create array and convert into list
        List<Integer> list= Arrays.asList(40,5,6,7,80,9,100,11,12,13,14);

        Optional<Integer> smallestNumber = list.stream().min(Integer::compareTo);
        System.out.println("Smallest number is :: " +smallestNumber.get());


    }
}

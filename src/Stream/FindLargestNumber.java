package Stream;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class FindLargestNumber {
    public static void main(String[] args) {

        // create array and convert into list
        List<Integer> list = Arrays.asList(1,2,3,40,5,6,7,80,9,101,11,12,13,14);

        Optional<Integer> largestNumber = list.stream().max((n1, n2) -> n1.compareTo(n2));
        System.out.println("Largest number is :: " +largestNumber.get());

        int minValue = Collections.min(list);
        System.out.println("Min Value : "+minValue);

        int maxValue = Collections.max(list);
        System.out.println("Max Value : "+maxValue);

        /*int largestNumber = list.get(0);
        for(int i = 1; i < list.size(); i++){
            if(list.get(i) > largestNumber){
                largestNumber = list.get(i);
            }
        }
        System.out.println("Largest element is: "+largestNumber);*/
    }
}

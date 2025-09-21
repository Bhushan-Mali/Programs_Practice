package Set;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindDuplicates {
    public static void main(String[] args) {

        List<Integer> numList = Arrays.asList(1,2,3,5,4,2,6,3,5,7,9,8);

        Set<Integer> unique = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();

        for (int num : numList){
            if (!unique.add(num)) {
                duplicates.add(num);
            }
        }
        System.out.println("Duplicate elements : "+duplicates);
    }
}

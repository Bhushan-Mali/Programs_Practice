package Array;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class DuplicateNumbers {

    public static void findDuplicateNumbers(int[] arr) {
        Set<Integer> set = new HashSet<>();
        ArrayList<Integer> list = new ArrayList<>();

        for (int num: arr) {
            if (!set.add(num)) {    //Set does not allow duplicate elements & stores only unique elements
                list.add(num);
            }
        }
        System.out.print("Duplicate numbers from array are: " + list);
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,4,2};
        findDuplicateNumbers(arr);
    }
}

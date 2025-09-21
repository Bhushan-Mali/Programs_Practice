package CodingSession.Day7.Array;

import java.util.*;

public class FindAndPrintDuplicates {

    public static void findDuplicates(int[] arr) {
        List<Integer> removedList = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for (int num: arr) {
            if (!set.add(num)) {        // when condition becomes false, cursor goes into block
                removedList.add(num);
            }
        }
        for (int num: removedList) {
            System.out.println(num);
        }
    }

    public static void main(String[] args) {
        int[] numArray = {2,9,5,7,2,6,9,3,3,4,5};
        findDuplicates(numArray);
    }
}

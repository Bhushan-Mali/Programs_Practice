package InterviewPrograms.Day1;

import java.util.HashSet;
import java.util.Set;

public class DuplicateFromArray {

    public static void findDuplicates(int[] arr) {
        Set<Integer> set = new HashSet<>();

        for (int num: arr) {
            if (!set.add(num)) {
                System.out.print(num + " ");
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,4,3,2};
        findDuplicates(arr);
    }
}

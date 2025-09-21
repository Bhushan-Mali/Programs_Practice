package CodingSession.Day7.Array;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicates {

    public static void removeDuplicateElements(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            if(set.add(arr[i])){
                list.add(arr[i]);
            }
        }
        for (int afterRemovingDuplicates : list) {
            System.out.print(afterRemovingDuplicates+" ");
        }
    }

    public static void main(String[] args) {
        int[] numArr = {5,3,5,6,8,3,7};
        removeDuplicateElements(numArr);
    }
}

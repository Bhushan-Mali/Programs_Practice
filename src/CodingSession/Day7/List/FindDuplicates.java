package CodingSession.Day7.List;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class FindDuplicates {

    public static void main(String[] args) {

        List<Integer> numList = Arrays.asList(5,3,5,6,8,3,7);

        for (int i = 0; i < numList.size(); i++) {
            for (int j = i+1; j < numList.size(); j++) {
                if (numList.get(i) == numList.get(j)) {
                    //if(Objects.equals(numList.get(i), numList.get(j)))
                    System.out.println(numList.get(i));
                }
            }
        }
    }
}

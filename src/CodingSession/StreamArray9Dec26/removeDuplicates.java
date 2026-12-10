package CodingSession.StreamArray9Dec26;

import java.util.Arrays;

public class removeDuplicates {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 20, 40, 40, 50};

        int[] afterRemoving = Arrays.stream(arr)
                .distinct()
                .toArray();

        System.out.println(Arrays.toString(afterRemoving));
    }
}

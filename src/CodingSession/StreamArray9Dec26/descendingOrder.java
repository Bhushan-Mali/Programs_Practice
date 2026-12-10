package CodingSession.StreamArray9Dec26;

import java.util.Arrays;
import java.util.Comparator;

// sort element in descending order
public class descendingOrder {
    public static void main(String[] args) {

        int[] arr = {50, 30, 10, 40, 20};

        int[] descendingOrder = Arrays.stream(arr)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .mapToInt(Integer::intValue)
                .toArray();

        System.out.println(Arrays.toString(descendingOrder));
    }
}

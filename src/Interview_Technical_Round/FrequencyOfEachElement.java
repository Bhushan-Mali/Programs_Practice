package Interview_Technical_Round;


import java.util.HashMap;
import java.util.Map;

public class FrequencyOfEachElement {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 3, 4, 2};

        Map<Integer, Integer> map = new HashMap<>();

        for (int num: arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);     // [1,1], [2,3], [3,2], [4,1]
        }

        System.out.println(map);

    }
}

//same program using Stream API

/*public static void main(String[] args) {
    int[] arr = {1, 2, 3, 2, 3, 4, 2};

    // Using a lambda expression for the grouping key
    Map<Integer, Long> map = Arrays.stream(arr)
            .boxed()
            .collect(Collectors.groupingBy(
                    num -> num, // Lambda expression replaces Function.identity()
                    Collectors.counting()
            ));

    System.out.println(map);
}*/

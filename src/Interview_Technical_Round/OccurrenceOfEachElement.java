package Interview_Technical_Round;

import java.util.HashMap;
import java.util.Map;

public class OccurrenceOfEachElement {

    public static void main(String[] args) {

        int[] arr = {1, 2, 1, 3, 4, 5, 3, 6, 6, 8};
        Map<Integer, Integer> map = new HashMap<>();

        for (int number: arr) {
            map.put(number, map.getOrDefault(number, 0)+1);
        }

        for (int key: map.keySet()){
            System.out.println("Key: "+key + " Occurrence: "+map.get(key));
        }
    }
}

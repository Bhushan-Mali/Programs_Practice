package Interview_Technical_Round;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class LeastOccurrence {
    public static void main(String[] args) {

        int[] arr = {1, 2, 1, 3, 4, 5, 3, 6, 6, 8};

        Map<Integer, Integer> map = new HashMap<>();

        // Step 1: Count occurrences of each element
        for (Integer number : arr) {
            // getOrDefault(key, defaultValue) : used to retrieve a value for a given key, but if the key doesn’t exist, then returns a default value instead of null.
            map.put(number, map.getOrDefault(number, 0)+1);
        }

        // Step 2: Find the minimum occurrence
        // min() : used to find the smallest element in a collection
        // values() : returns a Collection view of all the values present in map. This allows you to iterate over the values without accessing the keys.
        int minOccurrence = Collections.min(map.values());

        // Step 3: Find the first element with the minimum occurrence
        for (Integer num : arr){
            if(map.get(num) == minOccurrence){
                System.out.println(num);
                break;
            }
        }
    }
}

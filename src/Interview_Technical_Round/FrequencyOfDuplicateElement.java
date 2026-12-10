package Interview_Technical_Round;

import java.util.Map;
import java.util.TreeMap;

public class FrequencyOfDuplicateElement {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 3, 4, 2};
        Map<Integer, Integer> map = new TreeMap<>();

        for (int num: arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        System.out.println(map);
    }
}

package Map;

import java.util.HashMap;
import java.util.Map;

public class GetOrDefault {

    public static void main(String[] args) {

        Map<String, Integer> map = new HashMap<>();

        map.put("Banana",10);
        map.put("Apple",15);
        map.put("Grapes",12);
        map.put("Mango",5);
        map.put("Guava",18);

        //existing value
        System.out.println(map.getOrDefault("Grapes",0));

        //non-existing value
        System.out.println(map.getOrDefault("Orange",0));
    }
}

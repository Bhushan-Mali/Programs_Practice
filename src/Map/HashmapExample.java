package Map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

public class HashmapExample {

    public static void main(String[] args) {

        Map<Integer, String> obj = new HashMap<>();
        obj.put(10, "Shivani");
        obj.put(1, "Bhushan");
        obj.put(3, "Ganesh");
        obj.put(2, "Akash");

        /*for (int key : obj.keySet()) {
            System.out.println("key: " + key + " and" + " value: " + obj.get(key));
        }*/

        obj.entrySet().stream()
                .filter(element -> element.getValue().length() <= 6)
                .forEach(element -> System.out.println("Key: "+element.getKey()+" and "+" value: "+element.getValue()));

        //obj.forEach((key, value) -> System.out.println("key: "+key + " and"+ " value: "+value));
    }
}

package CodingSession.Day5.String;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupElementByLength {

    public static void groupElementByLength(List<String> fruits){
        Map<Integer, List<String>> group = fruits.stream()
                .collect(Collectors.groupingBy(String::length));

        for(int key: group.keySet()){
            System.out.println("length: "+key +" and values: "+group.get(key));
        }
    }


    public static void main(String[] args) {
        List<String> fruitList = Arrays.asList("MANGO", "BANANA", "APPLE", "CHERRY", "PINEAPPLE", "GUAVA");
        groupElementByLength(fruitList);
    }
}

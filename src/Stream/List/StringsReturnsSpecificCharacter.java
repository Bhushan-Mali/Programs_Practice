package Stream.List;

import java.util.Arrays;
import java.util.List;

public class StringsReturnsSpecificCharacter {


    public static void containsSpecificCharacter(List<String> list){
        List<String> filteredList = list.stream()
                .filter(element -> element.contains("Z"))
                .toList();
        filteredList.forEach(element -> System.out.println(element));
    }


    public static void main(String[] args) {
        List<String> names = Arrays.asList("Aakash","Bhushan","Ganesh","Harsha","Varsha","Resha","Zombie","Zebra");
        containsSpecificCharacter(names);
    }
}


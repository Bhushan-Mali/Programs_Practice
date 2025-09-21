package String;

import java.util.HashMap;
import java.util.Map;

public class CharacterOccurrence {


    public static void countCharOccurrence(String string){
        Map<Character, Integer> map = new HashMap<>();
        char[] ch = string.toCharArray();
        for (char singleChar : ch){
            map.put(singleChar, map.getOrDefault(singleChar,0)+1);
        }
        System.out.println("Character Frequencies: " + map);
    }



    public static void main(String[] args) {
        countCharOccurrence("programming");
    }
}

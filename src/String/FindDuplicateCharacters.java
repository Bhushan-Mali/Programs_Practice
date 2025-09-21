package String;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class FindDuplicateCharacters {

    public static void findDuplicateCharacters(String string){

        //we are creating map object to store character & its frequency pair
        Map<Character, Integer> map = new HashMap<>();

        //here we are adding each key and its associated value in map. So we will get a map object with a pair of char as key and integer as value
        for(char character : string.toCharArray()){
            map.put(character, map.getOrDefault(character, 0)+1);
        }

        //Printing duplicate characters
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if(entry.getValue() > 1){
                System.out.println(entry.getKey()+": "+entry.getValue());
            }
        }
    }

    public static void main(String[] args) {
        findDuplicateCharacters("bhushanmali");
    }
}
/* entrySet() : method returns a Set of key-value pairs (entries) in the HashMap
   getOrDefault(K key, V defaultValue) : method returns the value associated with the given key.
        If the key is not found in the map, it returns the specified default value instead. */
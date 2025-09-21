package CodingSession.Day6.String;

import java.util.Arrays;
import java.util.List;

public class LongestString {

    public static void findLongestString(List<String> list){
        String longestName = list.stream()
                .reduce((name1,name2) -> name1.length() > name2.length() ? name1 : name2)
                .orElseThrow();
        System.out.println("Longest Name is: "+longestName);
    }


    public static void main(String[] args) {
        List<String> string = Arrays.asList("Aakash","Bhushan","Ganesh","Harsha","Varsha","Resha","Vipula","Shivani","Pineapple");
        findLongestString(string);
    }
}

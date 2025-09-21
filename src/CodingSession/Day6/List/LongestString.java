package CodingSession.Day6.List;

import java.util.Arrays;
import java.util.List;

public class LongestString {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Akash", "Bhushan", "Ganesh", "Veena", "Om", "Sai");

        String longestString = names.stream()
                .reduce((name1, name2) -> name1.length() > name2.length() ? name1 : name2)
                .orElseThrow();

        System.out.println("Longest string from list is : "+longestString);
    }
}

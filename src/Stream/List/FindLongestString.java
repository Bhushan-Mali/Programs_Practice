package Stream.List;

import java.util.Arrays;
import java.util.List;

public class FindLongestString {


    public static void findLongestString(List<String> list){
         String longestString = list.stream()
                .reduce((n1, n2) -> n1.length() > n2.length() ? n1 : n2)
                .orElseThrow();
        System.out.println("Longest string is: " +longestString);
    }



    public static void main(String[] args) {
        List<String> names = Arrays.asList("Aakash","Bhushan","Ganesh","Harsha","Varsha","Resha","Vipula","Shivani","Pineapple");
        findLongestString(names);
    }
}

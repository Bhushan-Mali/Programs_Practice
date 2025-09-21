package CodingSession.Day5.String;

import java.util.Arrays;
import java.util.List;

public class FindLongestString {

    /* approach 1 using max() function */
    public static void findLongestString(List<String> fruits){
        String longestString = fruits.stream()
                .max((fruit1, fruit2) -> fruit1.length() - fruit2.length())
                .orElseThrow();
        System.out.println(longestString +" is the longest string");
    }


    /* approach 2 using reduce() function */
    public static void findLongestStringUsingReduce(List<String> players){
        String longestName = players.stream()
                .reduce((player1, player2) -> player1.length() > player2.length() ? player1 : player2)
                .orElseThrow();
        System.out.println(longestName +" is the longest string");
    }
    // The reduce() method in Java Streams is used for aggregation or combining elements into a single result.


    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("apple", "banana", "pineapple", "cherry", "blueberry");
        findLongestString(fruits);
        List<String> cricketers = Arrays.asList("Sachin", "Kapil Dev", "Dhoni", "Kohli", "Sunil", "");
        findLongestStringUsingReduce(cricketers);
    }
}

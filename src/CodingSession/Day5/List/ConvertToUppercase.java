package CodingSession.Day5.List;

import java.util.Arrays;
import java.util.List;

public class ConvertToUppercase {


    public static void convertToUppercase(List<String> playerList){
        List<String> convertedList = playerList.stream()
                .map(String::toUpperCase)
                .toList();
        System.out.println(convertedList);
    }

    public static void convertToLowercase(List<String> FruitList){
        List<String> convertedList = FruitList.stream()
                .map(String::toLowerCase)
                .toList();
        System.out.println(convertedList);
    }


    public static void main(String[] args) {
        List<String> playerList = Arrays.asList("Sachin", "Kapil Dev", "Dhoni", "Kohli", "Sunil", "Sehwag");
        convertToUppercase(playerList);
        List<String> FruitList = Arrays.asList("MANGO", "BANANA", "APPLE", "CHERRY", "PINEAPPLE", "GUAVA");
        convertToLowercase(FruitList);
    }
}

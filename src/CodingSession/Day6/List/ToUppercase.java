package CodingSession.Day6.List;

import java.util.Arrays;
import java.util.List;

public class ToUppercase {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Akash", "Bhushan", "Ganesh", "Veena", "Om", "Sai");

        List<String> uppercase = names.stream()
                .map(String::toUpperCase)
                .toList();

        uppercase.forEach(System.out::println);
    }
}

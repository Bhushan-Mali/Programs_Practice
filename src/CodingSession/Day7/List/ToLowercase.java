package CodingSession.Day7.List;

import java.util.Arrays;
import java.util.List;

public class ToLowercase {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Akash", "Bhushan", "Ganesh", "Veena", "Om", "Sai");

        List<String> lowercase = names.stream()
                .map(String::toLowerCase)
                .toList();

        lowercase.forEach(System.out::println);
    }
}

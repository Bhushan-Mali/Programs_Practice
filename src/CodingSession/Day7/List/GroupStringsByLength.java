package CodingSession.Day7.List;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupStringsByLength {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Akash", "Bhushan", "Ganesh", "Veena", "Om", "Sai");

        Map<Integer, List<String>> groupedByLength = names.stream()
                .collect(Collectors.groupingBy(String::length));

        groupedByLength.forEach((length, stringList) -> System.out.println("length "+length+": "+stringList));
    }
}

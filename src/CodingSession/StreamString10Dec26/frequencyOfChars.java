package CodingSession.StreamString10Dec26;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class frequencyOfChars {
    public static void main(String[] args) {

        String str = "Programming";

        HashMap<Character, Long> frequency = str.chars()
                                               .mapToObj(n -> (char) n)
                                               .collect(Collectors.groupingBy(
                                                       Function.identity(),
                                                       LinkedHashMap::new,
                                                       Collectors.counting()
                                               ));

        System.out.println(frequency);
    }
}

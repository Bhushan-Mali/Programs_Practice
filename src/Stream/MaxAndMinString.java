package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MaxAndMinString {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Bhushan","Ganesh","Aakash","Harsha","Ankit","Zebra");

        Optional<String> maxString = names.stream().max((s1, s2) -> s1.compareTo(s2));
        Optional<String> minString = names.stream().min(String::compareTo);

        System.out.println("Max string: " + maxString.get());
        System.out.println("Min string: " + minString.get());
    }
}

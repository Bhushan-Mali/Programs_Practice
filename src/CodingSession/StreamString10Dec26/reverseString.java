package CodingSession.StreamString10Dec26;

import java.util.stream.Stream;

public class reverseString {
    public static void main(String[] args) {

        String name = "Bhushan";

        String reversed = Stream.of(name)
                .map(n -> new StringBuilder(n).reverse().toString())
                .findFirst()
                .orElse("");
        System.out.println(reversed);
    }
}

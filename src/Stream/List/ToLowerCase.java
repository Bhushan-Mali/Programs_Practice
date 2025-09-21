package Stream.List;

import java.util.Arrays;
import java.util.List;

public class ToLowerCase {

    public static void convertToLowerCase(List<String> list) {
        List<String> convertedList = list.stream()
                .map(String::toLowerCase)
                .toList();
        convertedList.forEach(element -> System.out.println(element));

    }

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Aakash","Bhushan","Ganesh","Harsha","Varsha","Resha","Vipula","Shivani");
        convertToLowerCase(names);
    }
}

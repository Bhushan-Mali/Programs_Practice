package Stream.List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ToUpperCase {


    public static void convertToUpperCase(List<String> nameList) {
        List<String> convertedList = nameList.stream()
                .map(String::toUpperCase)
                .toList();
        convertedList.forEach(element -> System.out.println(element));
    }



    public static void main(String[] args) {

        List<String> names = Arrays.asList("Aakash","Bhushan","Ganesh","Harsha","Varsha","Resha","Vipula","Shivani","Pineapple");
        convertToUpperCase(names);
    }
}

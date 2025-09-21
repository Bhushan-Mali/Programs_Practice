package Stream.List;

import java.util.Arrays;
import java.util.List;

public class FilterElementsLengthGreaterThanThree {

    public static void lengthGreaterThanThree(List<String> list) {
        List<String> filteredElements = list.stream()
                .filter(name -> name.length() > 6)
                .toList();
        filteredElements.forEach(element -> System.out.println(element));
    }


    public static void main(String[] args) {
        List<String> names = Arrays.asList("Aakash","Bhushan","Ganesh","Harsha","Varsha","Resha","Vipula","Shivani");
        lengthGreaterThanThree(names);
    }
}

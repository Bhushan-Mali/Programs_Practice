package CodingSession.Day2;

import java.util.Arrays;
import java.util.stream.Stream;

/* merge two arrays using stream */
public class ConcatTwoArray {
    public static void main(String[] args) {

        String[] arr1 = {"Akash", "Bhushan", "Ganesh", "Umesh", "Mahesh", "Amol"};
        String[] arr2 = {"Sujit", "Tushar", "Vikas", "Rahul", "Sagar", "Anna"};

        String[] concatinatedString = Stream.concat(Arrays.stream(arr1), Arrays.stream(arr2))
                //.sorted()
                .toArray(String[]::new);    // Converts Stream<String> to String[]

        for (String string : concatinatedString){
            System.out.println(string);
        }
    }
}

/*
    String[]::new is equivalent to String[] array = stream.toArray(size -> new String[size]);
    Here, size -> new String[size] is a lambda expression that does the same thing as String[]::new.
*/

package Collection.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

// Problem statement : How can you sort ArrayList in descending order ?
// Solution : first sort and then reverse list elements

public class SortUsingArrayList {

    public static void main(String[] args) {

        ArrayList<String> languages = new ArrayList<>();

        languages.add("Java");
        languages.add("Python");
        languages.add("Angular");
        languages.add("C++");
        languages.add("HTML");

        /* for (String programmingLang : languages) {
           System.out.println("List of Programming Languages :: "+programmingLang);
        } */

        /* sort() method is used to sort the elements in ascending order */
        /* Collections.sort(languages);
           System.out.println(languages); */

        /* using Collections, reverse() method used to print elements in reverse order */
        /* Collections.reverse(languages);
           System.out.println(languages);*/

        /* first it will sort the elements in ascending order & then it will reverse the elements */
        languages.sort(Collections.reverseOrder());
        System.out.println(languages);

        /* first it will sort the elements in ascending order & then it will reverse the elements */
        languages.sort(Comparator.reverseOrder());
        System.out.println(languages);
    }
}

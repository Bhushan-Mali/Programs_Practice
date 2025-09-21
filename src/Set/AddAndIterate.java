package Set;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class AddAndIterate {
    public static void main(String[] args) {

        Set<String> set = new HashSet<>();
        set.add("Aakash");
        set.add("Bhushan");
        set.add("Bhushan");     //duplicate value not allowed in set, so it will not print
        set.add("Ganesh");
        set.add("Harsha");
        set.add("Varsha");
        set.add("Resha");
        set.add("Resha");       //duplicate value not allowed in set, so it will not print
        set.add("Vipula");
        set.add("");
        set.add("");
        set.add("");

        Iterator<String> list = set.iterator();
        while (list.hasNext()){
            String names = list.next();
            System.out.println(names);
        }

    }
}

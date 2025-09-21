package Collection.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ArraylistOperations {

	public static void main(String[] args) {
		
		ArrayList<String> languages = new ArrayList<>();
		languages.add("Java");
		languages.add("Python");
		languages.add("Ruby");
		languages.add(".Net");

		//iterate list using iterator
		System.out.println("List of languages ::");
		Iterator<String> languageList = languages.iterator();
		while (languageList.hasNext()) {
			String list = languageList.next();
			System.out.println(list);
		}

		System.out.println("is present :: " +languages.contains("Java"));
		System.out.println("is present :: " +languages.contains("java"));
		System.out.println(languages.get(0));
		System.out.println(languages.hashCode());
		System.out.println(languages.indexOf(".Net"));
		System.out.println(languages.lastIndexOf(".Net"));
		System.out.println(languages.isEmpty());
		System.out.println(languages.toString());
		System.out.println(languages.size());
		Collections.reverse(languages);
		System.out.println(languages);
		languages.clear();


	}
}

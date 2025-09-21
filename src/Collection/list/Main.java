package Collection.list;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;


public class Main {

	public static void main(String[] args) {
		
		Country countryObj = new Country();
		
		// returns country
		HashMap<String, HashMap<String, ArrayList<String>>> myStructure = countryObj.myCountry();
		System.out.println(myStructure);
		 
		// returns key only
		Set<String> key = myStructure.keySet();
		System.out.println(key);

		for (String mydata : myStructure.keySet())
		{			
			// returns values of key
			System.out.println(myStructure.get(mydata));
			
		}
		
	}
}

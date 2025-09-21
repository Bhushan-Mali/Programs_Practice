package Collection.list;

import java.util.ArrayList;
import java.util.HashMap;

public class Country {

	//write a java program that returns country with states and their cities.
	
	public HashMap<String, HashMap<String, ArrayList<String>>> myCountry() {
		ArrayList<String> alMh = new ArrayList<>();
		alMh.add("Mumbai");
		alMh.add("Pune");
		alMh.add("kolhapur");
		alMh.add("Nagpur");
		alMh.add("Nashik");
		
		ArrayList<String> alKt = new ArrayList<>();
		alKt.add("Bangalore");
		alKt.add("Manglore");
		alKt.add("Vijaynagar");
		
		ArrayList<String> alTn = new ArrayList<>();
		alTn.add("chennai");
		alTn.add("Thirunalveli");
		
		HashMap<String, ArrayList<String>> hmStates = new HashMap<>();
		hmStates.put("Maharashtra", alMh);
		hmStates.put("karnataka", alKt);
		hmStates.put("Tamilnadu", alTn);
		
		HashMap<String, HashMap<String, ArrayList<String>>> hmCountry = new HashMap<>();
		hmCountry.put("India", hmStates);
		
		return hmCountry;
	}
	
	
}

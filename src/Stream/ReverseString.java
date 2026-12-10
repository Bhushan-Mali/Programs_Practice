package Stream;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseString {

	public static void main(String[] args) {
		
		String name = "Bhushan Mali";
		
		List<String> stringList = IntStream.range(0, name.length())
				.mapToObj(i -> name.charAt(name.length() - i - 1))
				.map(String :: valueOf)
				.toList();
		stringList.forEach(System.out::print);
	
		char[] charArray = name.toCharArray();				// charArray[] = ['B','h','u','s','h','a','n','M','a','l','i'];
		for(int i=charArray.length-1; i>=0; i--) {
			System.out.print(charArray[i]);
		}
	}
}

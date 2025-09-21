
package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Calculate_CubeRoot {

	public static void main(String[] args) {
		
		List<Integer> intList = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
		
		List<Integer> cubeRootList = intList.stream().map(cubeRoot -> cubeRoot * cubeRoot * cubeRoot).toList();
		cubeRootList.forEach(System.out::println);

		// map() : used to transform each element to another object
	}
}

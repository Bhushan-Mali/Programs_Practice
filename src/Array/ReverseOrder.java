package Array;


public class ReverseOrder {
	public static void main(String[] args) {
		
		String fruits[] = {"Mango","Apple","Banana","Grapes","Chiku","Watermelon"};
		
		for (int i = fruits.length-1; i >= 0; i--) {
			System.out.println(fruits[i]);
		}
	}
}

package String;


public class ReverseString {
	
	public static void main(String[] args) {
		
		String name = "Hello,Bhushan Mali";
		char[] characterArray = name.toCharArray();
		
		// Approach 1 by Using StringBuilder Class in Java
		StringBuffer sb = new StringBuffer(name);
		sb.reverse();
		System.out.println("Reversed Name = "+sb);


		// Approach 2 by Using string as it is
		for(int i=name.length()-1; i>=0; i--) {
			System.out.print(name.charAt(i));
		}
		System.out.println();


		// Approach 3 by Using character array
		for (int i=characterArray.length-1; i>=0; i--) {
			System.out.print(characterArray[i]);
		}

	}
}
	
	

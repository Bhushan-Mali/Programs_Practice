package String;

public class ContainExample {

	public static void main(String[] args) {
		
		String sentence = "Hey how are you buddy ?";
		
		Boolean extractedText = sentence.contains("how are you");
		System.out.println(extractedText);
		
		String uppercase = sentence.toUpperCase();
		System.out.println(uppercase);

	}
}

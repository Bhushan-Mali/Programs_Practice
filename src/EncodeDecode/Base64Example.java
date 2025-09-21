package EncodeDecode;

import java.util.Base64;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;

public class Base64Example {
	
	public static void main(String[] args) {
		
		String password = "Bhushan@123";
		
		// get encoder from Base64
		Encoder encoder = Base64.getEncoder();
		// pass byte array to encode and get string containing encoded characters
		String encodedString = encoder.encodeToString(password.getBytes());
		System.out.println("Encoded string : "+ encodedString);
		
		// get decoder from base64
		Decoder decoder = Base64.getDecoder();
		// pass  string to decode and get newly-allocated byte array containing the decoded bytes.
		String decodedString = new String(decoder.decode(encodedString));
		System.out.println("Decoded string : "+ decodedString);
	}
}

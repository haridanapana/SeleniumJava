package Encrypt_Decrypt;

import java.util.Base64;

public class EncryptTest {


	    public static void main(String[] args) {
	        String originalInput = "vmoFyD4a3-)6e?pT";
	        
	        // Encode the input string
	        String encodedString = encodeBase64(originalInput);
	        System.out.println("Encoded String: " + encodedString);

	        // Decode the encoded string
	        String decodedString = decodeBase64(encodedString);
	        System.out.println("Decoded String: " + decodedString);
	    }

	    // Method to encode a string using Base64
	    public static String encodeBase64(String input) {
	        return Base64.getEncoder().encodeToString(input.getBytes());
	    }

	    // Method to decode a Base64 encoded string
	    public static String decodeBase64(String encodedInput) {
	        byte[] decodedBytes = Base64.getDecoder().decode(encodedInput);
	        return new String(decodedBytes);
	    }
	}

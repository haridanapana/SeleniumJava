package test;

public class PrintNumbersInAString {

	    public static void main(String[] args) {
	        // Input string
	        String input = "hello123world456adgj786";

	        // Initialize an empty string to store numbers
	        String number = "";

	        // Loop through each character in the string
	        for (int i = 0; i < input.length(); i++) {
	            char ch = input.charAt(i);

	            // Check if the character is a digit
	            if (ch >= '0' && ch <= '9') {
	                number += ch; // Append the digit to the number string
	            } 
	            else {
	                // If a non-digit is encountered and the number string is not empty, print it
	                if (!number.isEmpty()) {
	                    System.out.println(number);
	                    number = ""; // Reset the number string
	                }
	            }
	        }

	        // Print the last number if it exists
	        if (!number.isEmpty()) {
	            System.out.println(number);
	        }
	    }
	}


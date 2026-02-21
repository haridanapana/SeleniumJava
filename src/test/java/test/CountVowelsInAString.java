package test;


	import java.util.HashMap;
	import java.util.Map;
	import java.util.Scanner;

	public class CountVowelsInAString {
	    public static void main(String[] args) {
	        // Create a Scanner object for user input
	        Scanner scanner = new Scanner(System.in);

	        // Prompt the user to enter a string
	        System.out.print("Enter a string: ");
	        String input = scanner.nextLine();

	        // Call the method to count occurrences of each vowel
	        Map<Character, Integer> vowelCounts = countVowelOccurrences(input);

	        // Display the result
	        System.out.println("Occurrences of each vowel:");
	        for (Map.Entry<Character, Integer> entry : vowelCounts.entrySet()) {
	            System.out.println(entry.getKey() + " : " + entry.getValue());
	        }

	        // Close the scanner
	        scanner.close();
	    }

	    // Method to count occurrences of each vowel in a string
	    public static Map<Character, Integer> countVowelOccurrences(String str) {
	        // Create a map to store the count of each vowel
	        Map<Character, Integer> vowelCounts = new HashMap<>();

	        // Initialize the map with vowels and set their counts to 0
	        vowelCounts.put('a', 0);
	        vowelCounts.put('e', 0);
	        vowelCounts.put('i', 0);
	        vowelCounts.put('o', 0);
	        vowelCounts.put('u', 0);

	        // Convert the string to lowercase to handle case insensitivity
	        str = str.toLowerCase();

	        // Loop through each character in the string
	        for (int i = 0; i < str.length(); i++) {
	            char ch = str.charAt(i);
	            // Check if the character is a vowel
	            if (vowelCounts.containsKey(ch)) {
	                // Increment the count for the vowel
	                vowelCounts.put(ch, vowelCounts.get(ch) + 1);
	            }
	        }

	        return vowelCounts;
	    }
	}

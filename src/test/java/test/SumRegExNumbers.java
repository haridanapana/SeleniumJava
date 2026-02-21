/*
 * Explanation
	Pattern and Matcher: The Pattern class is used to define a regular expression pattern (\\d), which matches any digit. The Matcher class is used to find matches of this pattern in the input string.
	Finding Matches: The matcher.find() method is used to find each occurrence of a digit in the input string.
	Summing Digits: For each matched digit, matcher.group() retrieves the matched substring, which is then converted to an integer using Integer.parseInt(). The integer value is added to the sum.
	Output: The sum of all digits in the input string is printed.
 */

package test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SumRegExNumbers {

	public static int sumDigits(String input) {
		// Define the regular expression pattern to match digits
		Pattern pattern = Pattern.compile("\\d");
		Matcher matcher = pattern.matcher(input);

		int sum = 0;

		// Iterate through all matches
		while (matcher.find()) {
			// Convert the matched digit to an integer and add to the sum
			System.out.print(Integer.parseInt(matcher.group()));
			sum += Integer.parseInt(matcher.group());
		}

		return sum;
	}

	public static void main(String[] args) {
		String input = "abc123xyz45";
		int result = sumDigits(input);
		System.out.println("The sum of digits in the string is: " + result);
	}
}

package practice;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SumOfDigitsInRegEx {

	public static void main(String[] args) {
		String s = "abc123xyz45";

		Pattern pattern = Pattern.compile("\\d");
		Matcher matcher = pattern.matcher(s);

		int sum = 0;
		while (matcher.find()) {
			sum = sum + Integer.parseInt(matcher.group());
		}

		System.out.println("Sum of digits in a RegEx is " + sum);
	}

}

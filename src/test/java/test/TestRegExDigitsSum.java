package test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TestRegExDigitsSum {

	public static void main(String[] args) {
		String input = "abc123ys34&";

		Pattern pattern = Pattern.compile("\\d");
		Matcher matcher = pattern.matcher(input);

		int sum = 0;
		while (matcher.find()) {

			sum += Integer.parseInt(matcher.group());

		}
		System.out.println(sum);

	}

}

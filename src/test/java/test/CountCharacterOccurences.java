//Write a java program to count the total number of occurrences of a given character in a string without using any loop

package test;

public class CountCharacterOccurences {

	public static void main(String[] args) {

		String s = "Hello World";
		char c = 'l';

		System.out.println(s.length());
		System.out.println(s.replace(String.valueOf(c), "").length());
		int count = s.length() - s.replace(String.valueOf(c), "").length();

		System.out.println("Count of character " + c + " in string " + s + " is :" + count);

	}

}

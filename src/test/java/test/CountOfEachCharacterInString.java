//Java Program to Count Occurrences Of Each Character In String

package test;

import java.util.HashMap;

public class CountOfEachCharacterInString {

	public static void main(String[] args) {

		String s = "All is WeLl";
		countOfEachCharacter(s);
	}

	public static void countOfEachCharacter(String s) {

		char array[] = s.toCharArray();
		HashMap<Character, Integer> charCountmap = new HashMap<Character, Integer>();

		for (char c : array) {
			if (charCountmap.containsKey(c)) {
				charCountmap.put(c, charCountmap.get(c) + 1);
			} else {
				charCountmap.put(c, 1);
			}
		}
		System.out.println(charCountmap);
	}

}

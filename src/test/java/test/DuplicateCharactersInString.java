//Write a java program to find duplicate characters in a string
package test;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class DuplicateCharactersInString {

	public static void main(String[] args) {

		String s = "All is Well";
		System.out.println("Without Using Map");
		countOfEachCharacter(s);
		System.out.println("Using Map");
		countOfEachCharacterUsingEntrySet(s);
		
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
		Set<Character> characterInString = charCountmap.keySet();
		System.out.println("Duplicate Character in String");
		for (Character ch : characterInString) {
			if (charCountmap.get(ch) > 1) {
				System.out.println(ch + " Occurence count is " + charCountmap.get(ch));
			}
		}
	}

	public static void countOfEachCharacterUsingEntrySet(String s) {
        
		char array[] = s.toCharArray();
		HashMap<Character, Integer> charCountmap = new HashMap<Character, Integer>();

		for (char c : array) {
			if (charCountmap.containsKey(c)) {
				charCountmap.put(c, charCountmap.get(c) + 1);
			} else {
				charCountmap.put(c, 1);
			}
		}
		System.out.println("Duplicate Character in String using Map EntrySet");
		for (Map.Entry<Character, Integer> entry : charCountmap.entrySet()) {
			if (entry.getValue() > 1) {
				System.out.println("character "+entry.getKey() + " with count " + entry.getValue());
			}
		}
	}

}

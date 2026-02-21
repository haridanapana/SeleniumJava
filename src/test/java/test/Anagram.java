package test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;

public class Anagram {

	public static void main(String[] args) {

		String str1 = "listen";
		String str2 = "silent";
		if (isAnagramWithOutSort(str1, str2)) {
			System.out.println("is anagram");
		}

		if (isAnagramWithSort(str1, str2)) {
			System.out.println("is anagram");
		}
		System.out.println("Is Anargaram : " + str1 + " and " + str2 + "are " + is_Anagram_usingMap(str1, str2));

	}

	public static boolean isAnagramWithSort(String str1, String str2) {

		if (str1.length() != str2.length())
			return false;
		char array1[] = str1.toCharArray();
		char array2[] = str2.toCharArray();
		Arrays.sort(array1);
		Arrays.sort(array2);

		for (int i = 0; i < array1.length; i++) {
			if (array1[i] != array2[i])
				return false;
		}
		return true;

	}

	public static boolean isAnagramWithOutSort(String first, String second) {

		char[] charactersOfFirst = first.replaceAll("\\s", "").toLowerCase().toCharArray();
		char[] charactersOfSecond = second.replaceAll("\\s", "").toLowerCase().toCharArray();

		if (charactersOfFirst.length != charactersOfSecond.length) {
			return false;
		}

		int[] frequencies = new int[26];

		for (int i = 0; i < charactersOfFirst.length; i++) {
			frequencies[charactersOfFirst[i] - 'a']++;
			frequencies[charactersOfSecond[i] - 'a']--;
		}

		for (int frequency : frequencies) {
			if (frequency != 0)
				return false;
		}

		return true;
	}

	public static boolean is_Anagram_usingMap(String a, String b) {
		// Length of String Equal or not
		if (a.length() != b.length()) {
			return false;
		}

		// Create a HashMap
		HashMap<Character, Integer> map = new HashMap<>();

		// Using Loop to iterate String
		for (int i = 0; i < a.length(); i++) {

			if (map.containsKey(a.charAt(i))) {
				// If contains increase count by 1 for that
				// character
				map.put(a.charAt(i), map.get(a.charAt(i)) + 1);
			} else {
				// first occurence of the element
				map.put(a.charAt(i), 1);
			}
		}

		// Now loop over String b
		for (int i = 0; i < b.length(); i++) {

			// Checking current character already
			// exists in HashMap
			if (map.containsKey(b.charAt(i))) {
				// Maintaing the count in map
				map.put(b.charAt(i), map.get(b.charAt(i)) - 1);
			} else {
				return false;
			}
		}

		// Extract all keys of HashMap/map
		Set<Character> keys = map.keySet();

		// Checking if count of all the elements
		// are equal
		for (Character key : keys) {
			if (map.get(key) != 0) {
				return false;
			}
		}
		// Returning True as all keys are zero
		return true;
	}

}

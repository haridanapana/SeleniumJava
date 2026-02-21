package practice;

import java.util.HashMap;
import java.util.Map;

public class Anagram {

	public static void main(String[] args) {
		String s1 = "listen";
		String s2 = "silent";

		System.out.println("Given Strings \"" + s1 + "\" and \"" + s2 + "\" are anagrams : " + is_anagram(s1, s2));

	}

	private static boolean is_anagram(String s1, String s2) {
		if (s1.length() != s2.length()) {
			return false;
		}

		Map<Character, Integer> map = new HashMap<Character, Integer>();
		for (int i = 0; i < s1.length(); i++) {
			if (map.containsKey(map.get(s1.charAt(i)))) {
				map.put(s1.charAt(i), map.get(s1.charAt(i)) + 1);
			} else {
				map.put(s1.charAt(i), 1);
			}
		}

		for (int j = 0; j < s2.length(); j++) {
			if (map.containsKey(s2.charAt(j))) {
				map.put(s2.charAt(j), map.get(s2.charAt(j)) - 1);
			} else {
				return false;
			}
		}

		return true;
	}

}

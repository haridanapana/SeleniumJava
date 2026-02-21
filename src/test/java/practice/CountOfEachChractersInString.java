package practice;

import java.util.HashMap;
import java.util.Map;

public class CountOfEachChractersInString {

	public static void main(String[] args) {

		String s = "All is well";
		HashMap<Character, Integer> charCountmap = new HashMap<Character, Integer>();

		for (int i = 0; i < s.length(); i++) {
			if (charCountmap.containsKey(s.charAt(i))) {
				charCountmap.put(s.charAt(i), charCountmap.get(s.charAt(i)) + 1);
			} else {
				charCountmap.put(s.charAt(i), 1);
			}

		}
		System.out.println(charCountmap);
	}

}

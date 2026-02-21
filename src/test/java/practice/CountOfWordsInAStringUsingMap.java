package practice;

import java.util.HashMap;
import java.util.Map;

public class CountOfWordsInAStringUsingMap {

	public static void main(String[] args) {

		String s = "Bread butter and bread";
		String array[] = s.split(" ");

		Map<String, Integer> map = new HashMap<String, Integer>();

		for (String word : array) {
			if (map.containsKey(word.toLowerCase())) {
				map.put(word.toLowerCase(), map.get(word.toLowerCase()) + 1);
			} else {
				map.put(word.toLowerCase(), 1);
			}
		}
		System.out.println(map);

	}

}

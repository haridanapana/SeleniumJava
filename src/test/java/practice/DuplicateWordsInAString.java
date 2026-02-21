package practice;

import java.util.HashMap;
import java.util.Map;

public class DuplicateWordsInAString {

	public static void main(String[] args) {
		String s = "Bread Butter and bread";

		String words[] = s.split(" ");
		Map<String, Integer> wordCountMap = new HashMap<String, Integer>();

		for (String word : words) {
			if (wordCountMap.containsKey(word.toLowerCase())) {
				wordCountMap.put(word.toLowerCase(), wordCountMap.get(word) + 1);
			} else {
				wordCountMap.put(word.toLowerCase(), 1);
			}
		}

		for (Map.Entry<String, Integer> entry : wordCountMap.entrySet()) {
			System.out.println(entry.getKey() + " occurence count : " + entry.getValue());
		}
	}

}

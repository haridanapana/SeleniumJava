package test;

import java.util.HashMap;
import java.util.Map;

public class CountNoOfWordsInAStringUsingMap {

	public static void main(String[] args) {
		String s = "this is a test this is only a test";
		String words[] = s.split(" ");
		System.out.println("count of words" + words.length);
		Map<String, Integer> wordCount = new HashMap<String, Integer>();
		for (String word : words) {
			if (wordCount.containsKey(word)) {
				wordCount.put(word, wordCount.get(word) + 1);
			} else {
				wordCount.put(word, 1);
			}
		}
		System.out.println(wordCount);
		// Print the count of words
//		for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
//			System.out.println(entry.getKey() + " " + entry.getValue());
//		}
		
		for(Map.Entry<String,Integer> entry: wordCount.entrySet()) {
			System.out.println(entry.getKey()+" - "+entry.getValue());
		}
			


	}

}

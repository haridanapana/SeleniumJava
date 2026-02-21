//Write a java program to find the duplicate words and their number of occurrences in a string
package test;

import java.util.HashMap;
import java.util.Set;

public class DuplicateWordsInString {

	public static void main(String[] args) {

		duplicateWords("Bread butter and bread");

	}

	static void duplicateWords(String inputString) {

		String words[] = inputString.split(" ");
		HashMap<String, Integer> wordMap = new HashMap<String, Integer>();

		for (String word : words) {

			if (wordMap.containsKey(word.toLowerCase())) {
				wordMap.put(word.toLowerCase(), wordMap.get(word.toLowerCase()) + 1);
			} else {
				wordMap.put(word.toLowerCase(), 1);
			}
		}
		// Extracting all keys of word count
		Set<String> wordsInString = wordMap.keySet();

		for (String word : wordsInString) {
			System.out.println(word + " count of occurence " + wordMap.get(word));
		}

	}

}

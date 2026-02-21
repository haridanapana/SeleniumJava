//Write a java program to count the number of words in a string
package test;

import java.util.HashMap;
import java.util.Set;

public class CountNoOfWordsInString {

	public static void main(String[] args) {

		countWords("Bread butter and bread ");

	}

	static void countWords(String inputString) {

//		String words[] = inputString.split(" ");
//		System.out.println("Number of Words in a String is " + words.length);

		int count = 1;
		for (int i = 0; i < inputString.trim().length(); i++) {
			if (inputString.charAt(i) == ' ' && inputString.charAt(i + 1) != ' ') {
				count++;
				

			}
		}
		System.out.println("Number of Words in a String is without using string operation " + count);
	}

}

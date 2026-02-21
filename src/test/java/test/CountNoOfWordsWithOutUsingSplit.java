package test;

public class CountNoOfWordsWithOutUsingSplit {

	public static void main(String[] args) {
		// String str = "Hello, this is a test string";
		String str = "Bread, and Butter Bread";
		int wordCount = countWords(str);
		System.out.println("The number of words is: " + wordCount);
	}

	public static int countWords(String str) {
		if (str == null || str.isEmpty()) {
			return 0;
		}

		int wordCount = 0;
		boolean isWord = false;
		int endOfLine = str.length() - 1;

		for (int i = 0; i < str.length(); i++) {
			// if the char is a letter, word = true.
			if (Character.isLetter(str.charAt(i)) && i != endOfLine) {
				isWord = true;
				// if char isn't a letter and there have been letters before (word == true),
				// counter goes up.
			} else if (!Character.isLetter(str.charAt(i)) && isWord) {
				wordCount++;
				isWord = false;
				// last word of String; if it doesn't end with a non letter, it wouldn't count
				// without this.
			} 
			else if (Character.isLetter(str.charAt(i)) && i == endOfLine) {
				wordCount++;
			}
		}
		return wordCount;
	}
}

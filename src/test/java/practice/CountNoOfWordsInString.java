package practice;

public class CountNoOfWordsInString {

	public static void main(String[] args) {

		String s = "Bread and Butter Bread";
		int wordCount = 0;
		boolean isWord = false;
		int endofLine = s.length() - 1;
		for (int i = 0; i < s.length(); i++) {

			if (Character.isLetter(s.charAt(i)) && i != endofLine) {
				isWord = true;
			} else if (!Character.isLetter(s.charAt(i)) && isWord == true) {
				isWord = false;
				wordCount++;

			} else if (Character.isLetter(s.charAt(i)) && i == endofLine) {
				wordCount++;
			}
		}
		System.out.println(" No of words in String : \n" + s + " is  " + wordCount);

	}

}

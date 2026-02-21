package practice;

public class ReverseEachWordInAString {

	public static void main(String[] args) {

		String s = "Hello Welcome Java";
		String words[] = s.split(" ");
		String reverseString = "";

		for (int i = 0; i < words.length; i++) {
			String word = words[i];
			String reverseWord = "";
			for (int j = word.length() - 1; j >= 0; j--) {
				reverseWord = reverseWord + word.charAt(j);
			}
			reverseString = reverseString + " " + reverseWord;
		}
		System.out.println("reverse each word in a string : " + s + " is : " + reverseString);

	}

}

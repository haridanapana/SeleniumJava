package test;

public class ReverseStringAndReverseEachWordInAStringByRemovingDuplicateCharacters {

	public static void main(String[] args) {

		String s = "Hello How are youu";
		System.out.println("Original String: " + "\n" + s);
		System.out.println("ReverseStringAndEachCharcterReverseByRemovingDuplicates");
		String array[] = s.split(" ");

		for (int i = array.length - 1; i >= 0; i--) {

			char c[] = array[i].toCharArray();
			String subString = "";
			for (int j = c.length - 1; j >= 0; j--) {

				if (!subString.contains(String.valueOf(c[j]))) {
					subString = subString + String.valueOf(c[j]);

				}
			}
			System.out.print(subString + " ");

		}
	}
}

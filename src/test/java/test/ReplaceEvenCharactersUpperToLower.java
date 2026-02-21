package test;

public class ReplaceEvenCharactersUpperToLower {

	public static void main(String[] args) {
		String str = "JAva PRogram";
		StringBuilder result = new StringBuilder();

		for (int i = 0; i < str.length(); i++) {
			char c = str.charAt(i);
			if (i % 2 == 0) {
				if (c >= 'A' && c <= 'Z') {
					// Convert even-indexed uppercase letters to lowercase
					result.append((char) (c - 'A' + 'a'));
				}
//				else if (c >= 'a' && c <= 'z') {
//					// Convert even-indexed lowercase letters to uppercase
//					result.append((char) (c - 'a' + 'A'));
//				} 
				else {
					result.append(c);
				}
			} else {
				result.append(c);
			}
		}

		System.out.println(result.toString());
	}

}
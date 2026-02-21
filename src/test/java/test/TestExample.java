package test;

import java.util.Arrays;

public class TestExample {

	public static void main(String args[]) {

		String inputString = "Hello Java Programming";
		//avajd lrowo lleH
		char c[] = inputString.toCharArray();
		char res[] = new char[c.length];

		for (int i = 0; i < c.length; i++) {
			if (c[i] == ' ') {
				res[i] = ' ';
			}
		}

		int j = res.length - 1;
		for (int i = 0; i < c.length; i++) {
			if (c[i] != ' ') {
				if (res[j] == ' ') {
					j--;
				}

				res[j] = c[i];
				j--;
			}
		}

		System.out.println(String.valueOf(c)+"-->Reverse string by preserve positions -->" + String.valueOf(res));
	}

}

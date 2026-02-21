package test;

import java.util.Arrays;
import java.util.Scanner;

public class AnagramChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string s1");
		String s1 = sc.next();
		System.out.println("Enter a string s2");
		String s2 = sc.next();
		if (isAnagram(s1, s2)) {
			System.out.println(s1 + " and " + s2 + " are anagram");
		} else {
			System.out.println(s1 + " and " + s2 + " are not anagram");
		}

	}

	public static boolean isAnagram(String s1, String s2) {
		if (s1.length() != s2.length()) {
			return false;
		}
		int charCount[] = new int[256];
		for (int i = 0; i < s1.length(); i++) {
			charCount[s1.charAt(i)]++;
			System.out.println("After processing " + s1.charAt(i) + " from s1: " + Arrays.toString(charCount));
		}

		for (int i = 0; i < s2.length(); i++) {
			charCount[s2.charAt(i)]--;
			System.out.println("After processing " + s2.charAt(i) + " from s2: " + Arrays.toString(charCount));
		}

		for (int count : charCount) {
			if (count != 0) {
				return false;
			}
		}

		return true;
	}
}

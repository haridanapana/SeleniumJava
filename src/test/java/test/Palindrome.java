//Write a java program to find Palindrome number
package test;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		int num, rev = 0, remainder, b;
		Scanner sc = new Scanner(System.in);
		num = sc.nextInt();
		b = num;
		while (num > 0) {
			remainder = num % 10;
			num = num / 10;
			rev = rev * 10 + remainder;

		}
		System.out.println("Reverse" + rev);
		if (b == rev) {
			System.out.println("Given number " + rev + " is a Palindrome");
		} else {
			System.out.println("Given number" + rev + " is not a Palindrome");
		}

	}

}

package test;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		int num, i, fact = 1;
		System.out.println("Enter a Number");
		Scanner sc = new Scanner(System.in);
		num = sc.nextInt();
		for (i = 1; i <= num; i++) {
			fact = fact * i;
		}
		System.out.println("Factorial of a number " + num + " is " + fact);
	}

}

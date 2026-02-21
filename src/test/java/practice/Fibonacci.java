package practice;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to get the fibonacci number series");

		int n = sc.nextInt();
		int a = 0;
		int b = 1;
		int temp = 0;
		for (int i = 1; i <= n; i++) {

			System.out.println(a);
			temp = a + b;
			a = b;
			b = temp;

		}

	}

}

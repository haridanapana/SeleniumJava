package test;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		int num, i;
		System.out.println("Enter a Number");
		Scanner sc = new Scanner(System.in);
		num = sc.nextInt();
		for (i = 2; i < num; i++) {
			if (num % i == 0) {
				System.out.println(num + " Not a Prime");
				break;
			}
		}

		if (i == num) {
			System.out.println(num + " is a Prime");
		}

	}

}

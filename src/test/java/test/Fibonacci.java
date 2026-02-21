package test;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		int num, first = 0, second = 1, next;
		System.out.println("Enter a Number");
		Scanner sc = new Scanner(System.in);
		num = sc.nextInt();
		System.out.println("Fibonacci series are:");
		for (int i = 1; i <= num; i++) {
			System.out.println(first);
			next = first + second;
			first = second;
			second = next;
		
		}
	}

}

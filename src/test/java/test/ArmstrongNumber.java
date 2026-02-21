package test;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		int num, arm = 0, remainder, b;
		Scanner sc = new Scanner(System.in);
		num = sc.nextInt();
		b = num;
		while (num > 0) {
			remainder = num % 10;
			num = num / 10;
			arm = arm + remainder * remainder * remainder;

		}

		if (b == arm) {
			System.out.println("Given number " + b + " is a Armstrong");
		} else {
			System.out.println("Given number" + b + " is not a Armstrong");
		}

	}

}

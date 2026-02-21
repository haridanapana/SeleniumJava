//Write a java program to find number of digits in given number
package test;

import java.util.Scanner;

public class NumberOfDigits {

	public static void main(String[] args) {
		int num, rev = 0, count=0,b;
		Scanner sc = new Scanner(System.in);
		num = sc.nextInt();
		if(num<0) {
			num=num*-1;
		}
		else if(num==0) {
			num=1;
		}
		b=num;
		while (num > 0) {
			
			num = num / 10;
			count++;

		}
		System.out.println("No of digits in a given number "+b+" is " + count);
		System.out.println("No of digits in a given number is "+String.valueOf(b).length());
		

	}

}

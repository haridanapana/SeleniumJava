package test;

import java.util.Scanner;

public class SwapNumbersWithout3rdvariable {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
		  System.out.println("Enter First Number");
		  int a =sc.nextInt();
		  System.out.println("Enter Second Number");
		  int  b=sc.nextInt();
		 
		  System.out.println("Number before swap a="+a+ "and b="+b);
		  a=a+b;
		  b=a-b;
		  a=a-b;
		  System.out.println("Number after swap a="+a+ "and b="+b);
		  
		  
		 

	}

}

//Write a java program to reverse a string

package test;

public class ReverseString {

	public static void main(String[] args) {

		String s = "Welcome";
		

		// Approach 1
		char array[] = s.toCharArray();

		for (int i = array.length - 1; i >= 0; i--) {

			System.out.print(array[i]);
		}
		System.out.println();

		// Approach2
		String rev = "";
		for (int i = s.length() - 1; i >= 0; i--) {
			rev = rev + s.charAt(i);

		}
		System.out.println(rev);
		
		
		//Approach3
		
		StringBuilder sb=new StringBuilder("welcome");
		System.out.println(sb.reverse());
		sb.append(" Java");

		StringBuffer sb1=new StringBuffer("welcome");
		System.out.println(sb1.reverse());
		sb1.append(" Java");

	}

}

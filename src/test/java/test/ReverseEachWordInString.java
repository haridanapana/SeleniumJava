//Write a java program to reverse each word of a given string
package test;

public class ReverseEachWordInString {

//	public static void main(String[] args) {
//		String s = "Hello World";
//		String words[] = s.split(" ");
//		String reverseString = "";
//		for (int i = 0; i < words.length; i++) {
//			String word = words[i];
//			String reverseWord = "";
//			for (int j = word.length() - 1; j >= 0; j--) {
//				reverseWord = reverseWord + word.charAt(j);
//			}
//
//			reverseString = reverseString + reverseWord + " ";
//		}
//		System.out.println("Input String:" + s);
//		System.out.println("Reverse String:" + reverseString);
//
//	}
	
	//public class RevereseEachWordInAString{
		public static void main(String args[]){

		    String s="Hello world java";
			
			String words[]=s.split(" ");
			String reverseString = "";
			for(String word: words){
			 String reverseWord="";
			 for(int j=word.length()-1;j>=0;j--){
				 reverseWord=reverseWord+word.charAt(j);
			   }
			 
			 reverseString=reverseString+reverseWord+" ";
			 }  
			System.out.println(reverseString);
		}	

}

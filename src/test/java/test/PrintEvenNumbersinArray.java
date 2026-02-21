package test;



	import java.util.Arrays;

	public class PrintEvenNumbersinArray {
	    public static void main(String[] args) {
	        // Input integer array
	        int[] inputArray = {1, 3, 5, 7};

	        // Find the minimum and maximum values in the array
	        int min = inputArray[0];
	        int max = inputArray[0];
	        for (int num : inputArray) {
	            if (num < min) {
	                min = num;
	            }
	            if (num > max) {
	                max = num;
	            }
	        }

	        // Find and print the missing even numbers
	        System.out.println("Missing even numbers:");
	        for (int i = min; i <= max; i++) {
	         //   if (i % 2 == 0 && !contains(inputArray, i)) {
	        	   if (i % 2 == 0) {
	                System.out.println(i);
	            }
	        }
	    }

//	    // Helper method to check if an array contains a specific number
//	    public static boolean contains(int[] array, int value) {
//	        for (int num : array) {
//	            if (num == value) {
//	                return true;
//	            }
//	        }
//	        return false;
//	    }
	}


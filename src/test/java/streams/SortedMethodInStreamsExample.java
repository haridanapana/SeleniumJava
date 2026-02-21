package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortedMethodInStreamsExample {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(2, 5, 6, 1, 4, 9, 7, 8);

		List<Integer> sortedList = numbers.stream().sorted().collect(Collectors.toList());

		System.out.println("Ascending Order" + sortedList);// ascending order

		// descending order
		List<Integer> reverseSortedList = numbers.stream().sorted(Comparator.reverseOrder())
				.collect(Collectors.toList());
		System.out.println("Descending Order " + reverseSortedList);
		
		
		//Strings
		
		List<String> list = Arrays.asList("mahesh","prabash","ntr","nani");
		List<String> sortedStringList=list.stream().sorted().collect(Collectors.toList());
		System.out.println("Ascending Order" + sortedStringList);// ascending order
		List<String> reverseSortedStringList = list.stream().sorted(Comparator.reverseOrder())
				.collect(Collectors.toList());
		
		System.out.println("Descending Order " + reverseSortedStringList);
		
		
		

	}

}

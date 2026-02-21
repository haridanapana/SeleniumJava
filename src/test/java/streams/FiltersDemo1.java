package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FiltersDemo1 {

	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<Integer>();

		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);

		List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35);
		List<Integer> evenNumbers = new ArrayList<Integer>();
// without using streams
//		for (int n : numbers) {
//
//			if (n % 2 == 0) {
//				evenNumbers.add(n);
//			}
//		}
//		System.out.println(evenNumbers);
//		
		// using streams
		evenNumbers = numbers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
		System.out.println(evenNumbers);

		// dont want to store in any List but needs to print the even numbers use
		// foreach after applying the filters
		// in the foreach we have used consumer predefined functional interface which
		// takes the values as parameter but doesnt return any value
		numbers.stream().filter(n -> n % 2 == 0).forEach(n -> System.out.println(n));

		// in an alternate to the above we can write the statement as below
		numbers.stream().filter(n -> n % 2 == 0).forEach(System.out::println);

	}

}

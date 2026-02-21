package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatMapExample {

	public static void main(String[] args) {

		// map()
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
		List<Integer> result = numbers.stream().map(n -> n + 10).collect(Collectors.toList());
		// System.out.println(result);

		// flatMap()
		List<Integer> lst1 = Arrays.asList(1, 2);
		List<Integer> lst2 = Arrays.asList(3, 4);
		List<Integer> lst3 = Arrays.asList(5, 6);

		List<List<Integer>> finalList = Arrays.asList(lst1, lst2, lst3);
		List<Integer> finalresult = finalList.stream().flatMap(x -> x.stream().map(n -> n + 10))
				.collect(Collectors.toList());

		System.out.println(finalresult);
	}

}

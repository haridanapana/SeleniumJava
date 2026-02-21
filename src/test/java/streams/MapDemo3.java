package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapDemo3 {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(2, 3, 4, 5);
		List<Integer> result = new ArrayList<Integer>();
//		for (int n : numbers) {
//			System.out.println(n * 3);
//		}

		result = numbers.stream().map(n -> n * 3).collect(Collectors.toList());
		System.out.println(result);

	}

}

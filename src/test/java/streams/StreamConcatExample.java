package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.*;

public class StreamConcatExample {

	public static void main(String[] args) {

		List<String> animals = Arrays.asList("elephant", "horse", "cow");
		List<String> birds = Arrays.asList("parrot", "peacock");

		Stream<String> s1 = animals.stream();
		Stream<String> s2 = birds.stream();

		List<String> finalList = Stream.concat(s1, s2).collect(Collectors.toList());

		for (String item : finalList) {
			System.out.println(item);
		}

	}

}

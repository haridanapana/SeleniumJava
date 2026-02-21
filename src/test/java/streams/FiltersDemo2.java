//I want to filter those names whose length is greater than 6 and less than 6

package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FiltersDemo2 {

	public static void main(String[] args) {

		List<String> names = Arrays.asList("Melisandre", "Sansa", "Jon", "Daenerys", "Joffery");
		List<String> longNames = new ArrayList<String>();

		longNames = names.stream().filter((s -> s.length() > 6 && s.length() < 8)).collect(Collectors.toList());
		System.out.println(longNames);

		names.stream().filter((s -> s.length() > 6 && s.length() < 8)).forEach(System.out::println);

	}

}

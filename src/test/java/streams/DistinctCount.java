package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctCount {

	public static void main(String[] args) {

		// Distinct
		List<String> vehicles = Arrays.asList("Bike", "Car", "Bus", "Car", "Bus", "Bike");
		vehicles.stream().distinct().collect(Collectors.toList()).forEach(System.out::println);

		// Count
		long count = vehicles.stream().distinct().count();
		System.out.println(count);

		// limit
		vehicles.stream().limit(2).collect(Collectors.toList()).forEach(System.out::println);

	}

}

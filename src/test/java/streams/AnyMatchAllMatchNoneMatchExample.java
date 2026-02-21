package streams;

import java.util.HashSet;
import java.util.Set;

public class AnyMatchAllMatchNoneMatchExample {

	public static void main(String[] args) {

		Set<String> fruits = new HashSet<String>();

		fruits.add("one Apple");
		fruits.add("one Mango");
		fruits.add("two Apple");
		fruits.add("two mangoes");
		fruits.add("more grapes");

		// Anymatch
		boolean anyMatch = fruits.stream().anyMatch(value -> {
			return value.startsWith("one");
		});
		System.out.println(anyMatch); //true

		// AllMatch
		boolean allMatch = fruits.stream().allMatch(value -> {
			return value.startsWith("one");
		});
		System.out.println(allMatch); //false

		// noneMatch
		boolean noneMatch = fruits.stream().noneMatch(value -> {
			return value.startsWith("one");
		});
		System.out.println(noneMatch); //false

	}

}

package lamdaexpressions;

import java.util.function.Consumer;

public class ConsumerChaining {

	public static void main(String[] args) {

		Consumer<String> c1 = s -> System.out.println(s + " is white");
		Consumer<String> c2 = s -> System.out.println(s + " gives milk");
		Consumer<String> c3 = s -> System.out.println(s + " is eating grass");

		// c1.andThen(c2).andThen(c3).accept("Cow");

		Consumer<String> c4 = c1.andThen(c2).andThen(c3);
		c4.accept("Cow");

	}

}

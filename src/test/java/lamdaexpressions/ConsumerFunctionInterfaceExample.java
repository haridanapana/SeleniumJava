package lamdaexpressions;

import java.util.function.Consumer;

public class ConsumerFunctionInterfaceExample {

	public static void main(String[] args) {

		Consumer<String> c = s -> System.out.println(s);

		c.accept("Welcome");

	}

}

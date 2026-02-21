// if we want to do some operations and return some value then we need to go for function predefined functional interface

package lamdaexpressions;

import java.util.function.Function;

public class FunctionPredefinedInterfaceExamples {

	public static void main(String[] args) {

		Function<Integer, Integer> f = n -> n * n;

		System.out.println(f.apply(5));
		System.out.println(f.apply(10));
		System.out.println(f.apply(2));
        
		Function<String, Integer> fn = s -> s.length();

		System.out.println(fn.apply("Welcome"));
		System.out.println(fn.apply("Java Programming"));

	}

}

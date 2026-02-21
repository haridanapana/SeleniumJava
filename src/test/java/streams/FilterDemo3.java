// Filter nullvalues from the List	

package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterDemo3 {

	public static void main(String[] args) {

		List<String> words = Arrays.asList("cup", null, "forest", "sky", "book", null, "theatre");
		List<String> result = new ArrayList<String>();

		result = words.stream().filter(word -> word != (null)).collect(Collectors.toList());
		System.out.println(result);

		words.stream().filter(word -> word != (null)).forEach(System.out::println);
	}

}

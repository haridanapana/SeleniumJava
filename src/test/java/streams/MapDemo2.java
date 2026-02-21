package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapDemo2 {

	public static void main(String[] args) {

		List<String> vehicles = Arrays.asList("car", "bus", "bike", "train", "flight");
		List<String> vehiclesListInUpperCase = new ArrayList<String>();

//		for (String name : vehicles) {
//			
//			System.out.println(name.length());
//		}

		vehicles.stream().map(name -> name.length()).forEach(len -> System.out.println(len));
		vehicles.stream().map(name -> name.length()).forEach(System.out::println);

	}

}

package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapDemo1 {

	public static void main(String[] args) {

		List<String> vehicles = Arrays.asList("car", "bus", "bike", "train", "flight");
		List<String> vehiclesListInUpperCase = new ArrayList<String>();

//		for (String name : vehicles) {
//			vehiclesListInUpperCase.add(name.toUpperCase());
//
//		}
//		System.out.println(vehiclesListInUpperCase);

		vehiclesListInUpperCase = vehicles.stream().map(name -> name.toUpperCase()).collect(Collectors.toList());
		System.out.println(vehiclesListInUpperCase);
	}

}

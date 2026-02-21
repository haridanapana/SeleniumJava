package lamdaexpressions;

@FunctionalInterface
interface Cab {

	public void bookCab(String source, String destination);

}

public class FunctionInterfaceExample {

	public static void main(String[] args) {

		Cab cab = (source, destination) -> {
			System.out.println(" Ola cab is booked from " + source + " to " + destination);
		};
		cab.bookCab("Hyderabad", "Vizag");

	}

}

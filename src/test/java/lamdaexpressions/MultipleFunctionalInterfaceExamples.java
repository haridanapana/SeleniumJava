package lamdaexpressions;

import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

class Employee2 {
	String name;
	double salary;
	int experience;

	Employee2(String name, double sal, int exp) {
		this.name = name;
		this.salary = sal;
		this.experience = exp;

	}
}

public class MultipleFunctionalInterfaceExamples {
	public static void main(String[] args) {
		ArrayList<Employee2> arrayList = new ArrayList<Employee2>();
		arrayList.add(new Employee2("xyz", 50000.00, 5));
		arrayList.add(new Employee2("abc", 15000.00, 6));
		arrayList.add(new Employee2("cde", 30000.00, 3));
		arrayList.add(new Employee2("bcd", 25000.00, 2));

		Function<Employee2, Double> fn = e -> (e.salary * 20) / 100;

		Predicate<Double> p = b -> b >= 5000;

		Consumer<Employee2> c = emp -> {
			System.out.println("======================");
			System.out.println("Name: " + emp.name);
			System.out.println("Salary: " + emp.salary);
			System.out.println("Experience: " + emp.experience);
		};

		for (Employee2 e1 : arrayList) {

			double bonus = fn.apply(e1);
			if (p.test(bonus)) {
				c.accept(e1);
				System.out.println("Bonus: " + bonus);
			}
		}

	}

}
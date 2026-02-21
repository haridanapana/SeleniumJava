package lamdaexpressions;

import java.util.ArrayList;
import java.util.function.Function;

class Employee1 {
	String name;
	double salary;
	int experience;

	Employee1(String name, double sal, int exp) {
		this.name = name;
		this.salary = sal;
		this.experience = exp;

	}
}

public class FunctionExample {

	public static void main(String[] args) {
		ArrayList<Employee1> arrayList = new ArrayList<Employee1>();
		arrayList.add(new Employee1("xyz", 50000.00, 5));
		arrayList.add(new Employee1("abc", 15000.00, 6));
		arrayList.add(new Employee1("cde", 30000.00, 3));
		arrayList.add(new Employee1("bcd", 25000.00, 2));

		Function<Employee1, Double> fn = e -> {
			double sal = e.salary;

			if (sal >= 10000.00 && sal <= 20000.00) {

				return (sal * 10 / 100);
			} else if (sal > 20000.00 && sal <= 30000.00) {
				return (sal * 20 / 100);
			} else if (sal > 30000.00 && sal <= 50000.00) {
				return (sal * 30 / 100);
			} else {
				return (sal * 40 / 100);
			}
		};

		for (Employee1 e : arrayList) {
			double bonus = fn.apply(e);
			System.out.println(e.name + " salary is " + e.salary + " and bonus is " + bonus);
		}

	}

}

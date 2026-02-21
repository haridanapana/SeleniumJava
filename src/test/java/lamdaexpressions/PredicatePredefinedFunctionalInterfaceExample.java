//When we have conditional checks in our code then we can prefer using the Predicate predefined functional Interface

package lamdaexpressions;

import java.util.ArrayList;
import java.util.function.Predicate;

class Employee {
	String name;
	double salary;
	int experience;

	Employee(String name, double sal, int exp) {
		this.name = name;
		this.salary = sal;
		this.experience = exp;

	}
}

public class PredicatePredefinedFunctionalInterfaceExample {

	public static void main(String[] args) {
		// Example1
		Employee emp = new Employee("xyz", 50000.00, 5);

		Predicate<Employee> pr = e -> (e.salary > 20000.00 && e.experience >=2);

		System.out.println(pr.test(emp));

		// Example2
		ArrayList<Employee> arrayList = new ArrayList<Employee>();
		arrayList.add(new Employee("xyz", 50000.00, 5));
		arrayList.add(new Employee("abc", 15000.00, 6));
		arrayList.add(new Employee("cde", 30000.00, 3));
		arrayList.add(new Employee("bcd", 25000.00, 2));
        
		for (Employee e : arrayList) {

			if (pr.test(e)) {

				System.out.println(e.name + " " + e.salary + " " + e.experience);
			}
		}
	}

}
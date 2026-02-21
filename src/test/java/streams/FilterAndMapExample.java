package streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Employee {
	int empid;
	String empName;
	double salary;

	Employee(int id, String name, double sal) {
		this.empid = id;
		this.empName = name;
		this.salary = sal;
	}
}

public class FilterAndMapExample {

	public static void main(String[] args) {

		List<Employee> employeeList = new ArrayList<Employee>();
		employeeList.add(new Employee(101, "Akash", 10000));
		employeeList.add(new Employee(102, "Bharat", 20000));
		employeeList.add(new Employee(103, "charan", 30000));
		employeeList.add(new Employee(104, "Danush", 40000));
		employeeList.add(new Employee(105, "Esh", 50000));

		List<Double> employeeSalList = employeeList.stream().filter(employee -> employee.salary > 20000)
				.map(e -> e.salary).collect(Collectors.toList());

		System.out.println(employeeSalList);

	}

}

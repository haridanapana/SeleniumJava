package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Students {
	int id;
	String sname;
	int totalMarks;

	public Students(int id, String name, int marks) {
		this.id = id;
		this.sname = name;
		this.totalMarks = marks;

	}

	public int getId() {
		return this.id;
	}

	public String getName() {
		return this.sname;

	}

	public int getMarks() {

		return this.totalMarks;
	}
}

public class FilterAndMapDemo {

	public static void main(String[] args) {

		List<Students> cse = Arrays.asList(new Students(101, "Axar", 439), new Students(102, "Bhuvaneshwar", 459),
				new Students(101, "chahal", 460));

		List<Students> it = Arrays.asList(new Students(104, "Rohit", 489), new Students(105, "Virat", 499),
				new Students(106, "Rahul", 456));

		List<Students> mec = Arrays.asList(new Students(107, "SuryaKumar", 468), new Students(108, "bumra", 495),
				new Students(110, "RishabPanth", 449));

		List<List<Students>> allStudents = Arrays.asList(cse, it, mec);

		List<Students> meritStudents = allStudents.stream().flatMap(list -> list.stream())
				.filter(s -> s.totalMarks >= 450).collect(Collectors.toList());

		meritStudents.stream().filter(s -> s.totalMarks >= 490).limit(3)
				.forEach(stu -> System.out.println(stu.getName() + " " + stu.getMarks()));

		//meritStudents.forEach(student -> System.out.println(student.sname + "-" + student.totalMarks));

	}

}

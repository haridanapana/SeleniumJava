package streams;

import java.util.Arrays;
import java.util.List;

class Student {

	String name;
	int score;

	Student(String name, int score) {
		this.name = name;
		this.score = score;

	}

	public String getName() {

		return this.name;
	}

	public int getScore() {

		return this.score;
	}
}

public class ParallelStreams {

	public static void main(String[] args) {

		List<Student> studentList = Arrays.asList(new Student("Bob", 92), new Student("Carl", 90),
				new Student("Jay", 95), new Student("Smith", 85), new Student("scott", 50));

		// using stream() - sequential process
		studentList.stream().filter(s -> s.getScore() >= 80).limit(3)
				.forEach(stu -> System.out.println(stu.getName() + " " + stu.getScore()));

		// using stream - parallel process
		studentList.parallelStream().filter(s -> s.getScore() >= 80).limit(3)
				.forEach(stu -> System.out.println(stu.getName() + " " + stu.getScore()));

		// convert stream() to parallelStream() we have a method called parallel()

		studentList.stream().parallel().filter(s -> s.getScore() >= 80).limit(3)
				.forEach(stu -> System.out.println(stu.getName() + " " + stu.getScore()));

	}

}

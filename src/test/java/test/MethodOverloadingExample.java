package test;

public class MethodOverloadingExample {
	public static void main(String[] args) {
		Demo demo = new Demo();
		demo.display(10); // calls the method with integer argument
		demo.display("Hello"); // calls the method with string argument
	}
}

class Demo {
	void display(int num) {
		System.out.println("Display method with integer: " + num);
	}

	void display(String str) {
		System.out.println("Display method with string: " + str);
	}
}

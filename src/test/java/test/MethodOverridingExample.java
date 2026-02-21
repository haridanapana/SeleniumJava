/*
 * Method Overriding in Java is a feature that allows a subclass to provide a specific
 *  implementation of a method that is already provided by its parent class. 
 *  The method in the subclass must have the same name, return type, and parameters as 
 *  the one in its parent class. Method overriding is an example of runtime (or dynamic) polymorphism.
 */

package test;

public class MethodOverridingExample {
	public static void main(String[] args) {
		Animal myDog = new Dog();
		myDog.makeSound(); // Calls the method in Dog class
	}
}

class Animal {
	void makeSound() {
		System.out.println("The animal makes a sound");
	}
}

class Dog extends Animal {
	// This method overrides the method in Animal
	void makeSound() {
		System.out.println("The dog barks");
	}
}

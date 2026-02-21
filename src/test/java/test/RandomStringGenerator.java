package test;

import java.util.Random;
import java.util.UUID;

public class RandomStringGenerator {

	public static void main(String[] args) {
		Random rand = new Random();
		int randomInt = rand.nextInt(10000); // Generate a random integer between 0 (inclusive) and 100 (exclusive)
		System.out.println("Random Integer: " + randomInt);

		// Generate a random string
		String randomString = UUID.randomUUID().toString();
		System.out.println("Random String: " + randomString);

	}

}

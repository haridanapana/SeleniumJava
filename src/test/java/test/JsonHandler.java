package test;

import java.io.File;
import java.io.IOException;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonHandler {
	public static void main(String[] args) {
		try {
			ObjectMapper objectMapper = new ObjectMapper();
			// Read JSON file into a Map
			Map<String, Object> jsonData = objectMapper.readValue(new File("SampleTest.json"), Map.class);
			System.out.println("JSON Content:");
			System.out.println(jsonData);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}

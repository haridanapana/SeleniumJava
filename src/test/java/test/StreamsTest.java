package test;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsTest {

	public static void main(String[] args) {
		
		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(2);
		al.add(6);
		al.add(9);
		al.add(10);
		al.add(20);
		
		System.out.println(al);
		
		List<Integer> l=al.stream().filter(i->i%2==0).collect(Collectors.toList());
		System.out.println(l);

	}

}

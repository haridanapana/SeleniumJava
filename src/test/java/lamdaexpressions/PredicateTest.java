package lamdaexpressions;

import java.util.function.Predicate;

public class PredicateTest {

	public static void main(String[] args) {
		
		Predicate <Integer> p=i->(i>10);
		System.out.println(p.test(20));

	}
	
	//Runnable, Callable, Compare, ActionListener
	//run    call         compareTo    actionPerformed
	
	//Predicate function  Consumer  Supplier
	// test()   apply()   accept()   get()

}

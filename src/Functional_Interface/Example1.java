package Functional_Interface;


/*
 * An interface which contains only one abstract method, known as Functional Interface.
 * It is also known Single Abstract Method interface or SAM interfaces.
 * It can have any number of default & static methods.
 * It must annotated with @FunctionalInterface annotation.
 * Runnable, Comparator, Comparable, Predicate are the examples of functional interfaces.
*/


@FunctionalInterface
public interface Example1 {

	//method 1
	abstract void say(String msg);
	
	//method 2
	public static int add(int a, int b) {
		int result = a + b;
		System.out.println("Addition of a & b = "+result);
		return result;
	}
}

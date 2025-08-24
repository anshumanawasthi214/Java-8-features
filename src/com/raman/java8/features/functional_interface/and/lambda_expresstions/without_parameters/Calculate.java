package com.raman.java8.features.functional_interface.and.lambda_expresstions.without_parameters;


@FunctionalInterface
public interface Calculate {

	//Only one abstract method
	void printName();
	
	
	//N number of default methods
	default void defaultMethodOne(){
		System.out.println("This is default method one");
	}
	default void defaultMethodTwo(){
		System.out.println("This is default method two");
	}
	default void defaultMethodThree(){
		System.out.println("This is default method three");
	}
	static void staticMethodOne() {
		System.out.println("This is Static method one");
	}
	static void staticMethodTwo() {
		System.out.println("This is Static method two");
	}
	static void staticMethodThree() {
		System.out.println("This is Static method three");
	}
}

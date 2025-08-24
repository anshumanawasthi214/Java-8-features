package com.raman.java8.features.functional_interface.and.lambda_expresstions.with_parameters;


@FunctionalInterface
public interface CalcOperation extends DummyInterface {
		double calcOperationsPrintName(int val1,int val2);
		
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

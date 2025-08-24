package com.raman.java8.features.default_and_static.interfaces;

public interface InterfaceOne {
		//Abstract methods /non implemented methods
		void printHello();
		String getMessage();
		
		
		//Trying to Define implementation methods
		static void staticMethodOne() {
			System.out.println("Hello Data");
		}
		
		default void defaultMethodOne() {
			System.out.println("Inside default method");
		}
		
		default void abc() {
			System.out.println("This is method abc from interface 1");
		}
		
		
		default String defaultMethodTwo() {
			return "This is Default two method:";
		}
		
}

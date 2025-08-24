package com.raman.java8.features.default_and_static.interfaces;

public class InterfaceOneImpl implements InterfaceOne,InterfaceTwo {

	@Override
	public void printHello() {
		defaultMethodOne();
	System.out.println("Greeting hello");

	}

	@Override
	public String getMessage() {
		// TODO Auto-generated method stub
		return "Getting Response";
	}
	
	public void defaultMethodOne() {
		System.out.println("Inside implemented class default method");
	}

	@Override
	public void abc() {
		// TODO Auto-generated method stub
		InterfaceOne.super.abc();
		InterfaceTwo.super.abc();

		
	}
	

}

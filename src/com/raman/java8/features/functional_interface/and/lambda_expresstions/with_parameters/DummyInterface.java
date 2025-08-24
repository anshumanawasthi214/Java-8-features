package com.raman.java8.features.functional_interface.and.lambda_expresstions.with_parameters;

public interface DummyInterface {

	
	default void dummyDefaultMethod1(){
		System.out.println("This is dummy default Method 1 from Dummy interface. ");
	}
	
	static void dummyStaticMethod1() {
		System.out.println("This is dummy static Method 1 from Dummy interface. ");
	}
	
}

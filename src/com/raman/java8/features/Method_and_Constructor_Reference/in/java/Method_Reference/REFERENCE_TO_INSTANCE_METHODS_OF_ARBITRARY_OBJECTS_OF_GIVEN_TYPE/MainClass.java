package com.raman.java8.features.Method_and_Constructor_Reference.in.java.Method_Reference.REFERENCE_TO_INSTANCE_METHODS_OF_ARBITRARY_OBJECTS_OF_GIVEN_TYPE;

import java.util.Arrays;

public class MainClass {

	public static void main(String args[]) {
		
		String values[]= {"ABC","Akash","Vijay","Akshat","Sekhar","Suman"};
		//Arrays.sort(values,(o1,o2)->o1.compareToIgnoreCase(o2));
		
		Arrays.sort(values,String::compareToIgnoreCase);
		System.out.println(values);
		for(String val:values) {
			System.out.print(val+" ,");
		}
	}
}

package com.raman.java8.features.Method_and_Constructor_Reference.in.java.Method_Reference;

public class MethodReferenceDemo{

	public static void main(String args[]) {
		
		
		//Lambda Expression Implementation of Abstract methods
		
		ConverToUpperCase toUpperCase=(a)->{
				return a.toUpperCase();
		};
		
		
		//Method References 
		ConverToUpperCase upperCaseTwo=String::toUpperCase;
		
		
		
		System.out.println(toUpperCase.convertToUpperCase("anshuman awasthi"));
		System.out.println(upperCaseTwo.convertToUpperCase("This is an apple."));

		
	}

}

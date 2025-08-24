package com.raman.java8.features.predefined.functional.interfaces.FUNCTION_INTERFACE;

import java.util.function.Function;

public class FunctionDemo {

	public static void main(String[] args) {

//				 Requirement: Find half value from given value
				 Function<Integer,Double> halfValue=i->i/2.0;
				 Double result=halfValue.apply(5);
				 System.out.println(result);
// 				Abstract Method of Function Interface ->  apply()
		
// 				Requirement: Convert given String to Upper Case 
				Function<String,String> upperCase=String::toUpperCase;	
				String result1=upperCase.apply("jai shree Ram , jai shree Shyam , jai shree Radhe Radhe");
				System.out.println(result1);
			
//					Default methods of Function Interface-> andThen() & compose()
				
// 	  1.  		Requirement: First perform null check  [----AndThen Function()----]
				Function<String,String> nullCheck=s->s==null?"Enter some Valid Value":s;
				System.out.println(nullCheck.andThen(upperCase).apply(null));
				
				
//   2.			Requirement: First perform upper case then check null (Opposite of AndThen Function())
				System.out.println(nullCheck.compose(upperCase).apply("This is the compose value"));
			
				
				
// 				Static method of Function Interface -> identity()
				
				Function<Integer,Integer> identicalValue=Function.identity();
				System.out.println(identicalValue.apply(12));
	}

}

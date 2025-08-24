package com.raman.java8.features.predefined.functional.interfaces.CONSUMER_INTERFACE;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerMain {
	public static void main(String args[]) {
		
		List<String> names=List.of("names","abc","XyZ","MNO","abfDDHDkd");
		Consumer<String> printUpperCase=st->System.out.println(st.toUpperCase());
		
		printUpperCase.accept("Employee is hree");
		
		names.forEach(printUpperCase);
		
		
		List<String> newValues=new ArrayList<>();
		Consumer<String> addToList=	st->newValues.add(st.toUpperCase());
		names.forEach(addToList);
		System.out.println(newValues);
	}
}

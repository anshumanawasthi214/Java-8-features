package com.raman.java8.features.predefined.functional.interfaces.SUPPLIER_INTERFACE;

import java.time.LocalDateTime;
import java.util.function.Supplier;

public class SupplierMain {
	public static void main(String args[]) {
		
		
		//Get date and time always
		Supplier<LocalDateTime> dateTime=()->LocalDateTime.now();
		System.out.println(dateTime.get());
		
		System.out.println(dateTime.get());
		
		printDate(dateTime.get());	
		

	}
	public static void printDate(LocalDateTime dateTime) {
		System.out.print(dateTime);
	}
}
	 	
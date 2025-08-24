package com.raman.java8.features.default_and_static.interfaces;

public interface InterfaceTwo {

	default void abc() {
		System.out.println("This is method abc from interface 2");
	}
	
	default void SayHello() {
		System.out.print("Interface 2 Message");
	}
}

package com.raman.java8.features.Method_and_Constructor_Reference.in.java.Method_Reference.CONSTRUCTOR_REFERENCE;

public class MainClass {

	public static void main(String[] args) {

		//Employee e=new Employee();	
		GetEmployeeInstance employee=Employee::new;
		Employee emp=employee.getEmployee(100, "Rajesh");
		System.out.println(emp.getId());
		System.out.println(emp.getName());
	}

}

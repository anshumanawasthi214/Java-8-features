package com.raman.java8.features.Method_and_Constructor_Reference.in.java.Method_Reference.REFERENCE_TO_STATIC_METHOD;

public class StaticMethodReferencesDemo {

	public static void main(String[] args) {
		//  Static methods are accessed with className
			EmployeeValidation employeeValid=Employee::isValidEmployee;
			
			
			
			//Validating employee Details:
			Employee emp1=new Employee();
//			emp1.setId(1);
//			emp1.setName("Hitesh");
			System.out.println(employeeValid.isValidEmploye(emp1));
	}

}

package com.raman.java8.features.Method_and_Constructor_Reference.in.java.Method_Reference.REFERENCE_TO_INSTANCE_METHODS;


public class InstanceMethodReference {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Create Instance for the class
		Employee employee =new Employee();
		
		//Accessing non static method with | instance name
		//								   V
		EmployeeValidation employeeValid=employee::isValidEmployee;
		
		//Accessing non static method with class Name
		EmployeeValidation salaryValid=Employee::validSalary;
		//Validating employee Details:
		Employee emp1=new Employee();
		emp1.setId(1);
		emp1.setName("Hitesh");
		emp1.setSalary(690000 );
		System.out.println(employeeValid.isValidEmploye(emp1));
		
		
		System.out.println(salaryValid.isValidEmploye(emp1));
	}

}

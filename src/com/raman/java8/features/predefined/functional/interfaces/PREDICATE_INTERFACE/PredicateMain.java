package com.raman.java8.features.predefined.functional.interfaces.PREDICATE_INTERFACE;

import java.util.function.Predicate;

public class PredicateMain {

	public static void main(String[] args) {

		//Verify age>21 years
		
		Predicate<Integer> ageCheck= age-> age>=21;
		System.out.println(ageCheck.test(22));
		System.out.println(ageCheck.test(18));
		if(ageCheck.test(45)) {
			System.out.println("eligible");
		}
		
		
		Employee emp=new Employee();
		emp.setId(2);
		emp.setName("Rajesh");
		emp.setSalary(27000);
		emp.setGender("Male");
		
		Predicate<Employee> empSalaryCheck=e->e.getSalary()>=25000;
		
		if(empSalaryCheck.test(emp)) {
			System.out.println("Above 25000");
		}
		else {
			System.out.println("less than 25000");
		}
		
		Predicate<Employee> empGenderCheck=e->e.getGender().equalsIgnoreCase("female");
		
		//and 
		System.out.println(empSalaryCheck.and(empGenderCheck).test(emp));
		
		//or
		System.out.println(empSalaryCheck.or(empGenderCheck).test(emp));

		//negate
		System.out.println(empSalaryCheck.negate().test(emp));
		
		//isEqual
		Predicate<Employee>empIsEqual=Predicate.isEqual(emp);
		Employee emp2=new Employee();
		emp2.setId(2);
		emp2.setName("Karan");
		emp2.setGender("Male");
		emp2.setSalary(34000);
		boolean result=empIsEqual.test(emp2);
		System.out.println(result);
		
	}

}

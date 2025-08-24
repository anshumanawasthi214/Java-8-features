package com.raman.java8.features.Method_and_Constructor_Reference.in.java.Method_Reference.CONSTRUCTOR_REFERENCE;

public class Employee {

	private int id;
	private String name;
	private String gender;
	private double salary;
	
	
	//constructor
	 Employee(){
		 System.out.println("This is employee Constructor with no data");
	 }
	
	 Employee(int id,String name){
		 System.out.println("This is the constructor with data");
		 this.id=id;
		 this.name=name;
		 
	 }
	// method
	 boolean isValidEmployee(Employee employee) {
		
		//id and name should be present;
		if(employee.getId()!=0 && employee.getName()!=null) {
			return true;
		}
		else {
			return false;
		}
		
	}
	//No method Arguments
	boolean validSalary() {
		if(this.getSalary()!=0) {
			return true;
		}
		else {
			return false;
			
		}
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
}

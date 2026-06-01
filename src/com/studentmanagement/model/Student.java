package com.studentmanagement.model;

public class Student  extends Person {

	 public Student() {
	        super();
	    }

	    public Student(int id, String name, int age) {
	        super(id, name, age);
	    }

	@Override
	public void displayDetails() {
	    System.out.println("ID: " + getId());
	    System.out.println("Name: " + getName());
	    System.out.println("Age: " + getAge());
	}

	


	
}

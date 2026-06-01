package com.studentmanagement.service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

import com.studentmanagement.model.Student;

public class StudentService  implements IStudentOperations{
	
	private ArrayList<Student> students = new ArrayList<>();

	private Scanner scanner = new Scanner(System.in);
	
	@Override
	public void addStudent() {

	    System.out.print("Enter ID: ");
	    int id = scanner.nextInt();

	    if(id <= 0) {
	        System.out.println("Please Enter Valid ID");
	        return;
	    }

	    for(Student s : students) {
	        if(s.getId() == id) {
	            System.out.println("Student ID Already Exists");
	            return;
	        }
	    }

	    scanner.nextLine();

	    System.out.print("Enter Name: ");
	    String name = scanner.nextLine();

	    if(name.isBlank()) {
	        System.out.println("Name Cannot Be Empty");
	        return;
	    }

	    System.out.print("Enter Age: ");
	    int age = scanner.nextInt();

	    if(age <= 0 || age > 60) {
	        System.out.println("Please Enter Valid Age");
	        return;
	    }

	    Student student = new Student();
	    student.setId(id);
	    student.setName(name);
	    student.setAge(age);

	    students.add(student);

	    System.out.println("Student Added Successfully");
	}
		
		
		


	@Override
	public void viewStudents() {
		
		if(students.isEmpty()) {
			System.out.println("No Student Found! ");
			return;
		}
		
		for(Student student: students) {
			student.displayDetails();
			 System.out.println("----------------");
			
		}
		
	}

	@Override
	public void searchStudentById() {
		
		System.out.println("Enter Student ID: ");
		
		int id= scanner.nextInt();
		
		if(students.isEmpty()) {
		    System.out.println("No Students Available");
		    return;
		}
		
		 for(Student student : students) {
		        if(student.getId() == id) {
		          student.displayDetails();
		            return;
		        }
		    }
		 System.out.println("Student with ID: " + id + " Not Found!");
		
		
	}
	
	
	@Override
	public void deleteStudent() {

	    if(students.isEmpty()) {
	        System.out.println("No Students Available");
	        return;
	    }

	    System.out.print("Enter Student ID: ");

	    int id = scanner.nextInt();

	    Iterator<Student> iterator = students.iterator();

	    while(iterator.hasNext()) {

	        Student student = iterator.next();

	        if(student.getId() == id) {

	            iterator.remove();

	            System.out.println("Student Removed Successfully!");

	            return;
	        }
	    }

	    System.out.println("Student Not Found!");
	}
	

}

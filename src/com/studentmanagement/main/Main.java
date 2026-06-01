package com.studentmanagement.main;

import java.util.Scanner;

import com.studentmanagement.service.IStudentOperations;
import com.studentmanagement.service.StudentService;

public class Main {
	
	public static void main(String args[]) {
	
	
		IStudentOperations service = new StudentService();
		try (Scanner scanner = new Scanner(System.in)) {
			while(true) {

			    System.out.println("1. Add Student");
			    System.out.println("2. View Students");
			    System.out.println("3. Search Student");
			    System.out.println("4. Delete Student");
			    System.out.println("5. Exit");

			    int choice = scanner.nextInt();

			    switch(choice) {

			        case 1:
			            service.addStudent();
			            break;

			        case 2:
			            service.viewStudents();
			            break;

			        case 3:
			            service.searchStudentById();
			            break;

			        case 4:
			            service.deleteStudent();
			            break;

			        case 5:
			            System.exit(0);

			        default:
			            System.out.println("Invalid Choice");
			    }
			}
		}
	}

}

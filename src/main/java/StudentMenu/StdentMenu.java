package StudentMenu;

import java.sql.Connection;
import java.util.Scanner;

import ConnectionPool.ConnectionPool;
import EnrollmentsCrudOperation.EnrollmentCrud;
import Functions.Function;
import StudentCrudOperation.StudentCrud;

public class StdentMenu {
	public static void main(String[] args) {
		Connection c=ConnectionPool.receive();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("                      Student Menu                 ");
		System.out.println("Register new Student  /  Update student Profile  /  Enroll in a Course  /  View Enrolled Courses  /  view Grades  /  View GPA");
		
		System.out.println("Enter : ");
		String option=sc.next();
		
		switch(option) {
		case "register":
			StudentCrud.studentCreate(c);
			break;
		case "update":
			StudentCrud.studentUpdate(c);
			break;
		case "enroll":
			EnrollmentCrud.enrollmentCreate(c);
			break;
		case "enrolled":
			EnrollmentCrud.enrollmentFetch(c);
			break;
		case "grades":
			EnrollmentCrud.viewGrade(c);
			break;
		case "gpa":
			Function.getAvg(c);
			break;
		default:
			System.out.println("No Sutable Result Found!");
			break;
		}
	}
}

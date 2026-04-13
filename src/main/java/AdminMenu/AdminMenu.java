package AdminMenu;

import java.sql.Connection;
import java.util.Scanner;

import ConnectionPool.ConnectionPool;
import CourseCrudOperation.CourseCrud;
import EnrollmentsCrudOperation.EnrollmentCrud;
import StoredProcedures.StoredProcedure;
import StudentCrudOperation.StudentCrud;

public class AdminMenu {
	static Scanner sc=new Scanner(System.in);
	
	public static void main(String[] args) {
		Connection c=ConnectionPool.receive();
		System.out.println("                         Admin Menu                   ");
		System.out.println("Add/Update/Delete Courses   /   "+"View all Students   /   "+"View all Courses   /   "+"View all Enrollments   /   "+"Assign Grades");
		System.out.println("Enter : ");
		String option=sc.next();
		
		switch(option) {
		case "add":
			CourseCrud.courseCreate(c);
			break;
		case "update":
			CourseCrud.courseUpdate(c);
			break;
		case "delete":
			CourseCrud.courseDelete(c);
			break;
		case "students":
			StudentCrud.studentFetch(c);
			break;
		case "courses":
			CourseCrud.courseFetch(c);
			break;
		case "enrollments":
			EnrollmentCrud.enrollmentFetch(c);
			break;
		case "assigngrade":
			StoredProcedure.assignGrade(c);
			break;
		default:
			System.out.println("Not Sutable Result Found!");
			break;
		}
	}
}

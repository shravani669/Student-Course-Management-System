package EnrollmentsCrudOperation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import ConnectionPool.ConnectionPool;

public class EnrollmentCrud {
static Scanner sc=new Scanner(System.in);
	
	public static void enrollmentCreate(Connection c) {
		try {
//			Connection c=ConnectionPool.receive();
			String insert="insert into enrollments values(?,?,?,?)";
			PreparedStatement pst=c.prepareStatement(insert);
			System.out.println("Enter how many Enrollments you want to add:");
			int count=sc.nextInt();
			
			for(int i=1;i<=count;i++) {
				System.out.println("Enter the id:");
				pst.setInt(1, sc.nextInt());
				
				System.out.println("Enter the Student_id:");
				pst.setInt(2, sc.nextInt());
				
				System.out.println("Enter the Course_id:");
				pst.setInt(3, sc.nextInt());
				
				System.out.println("Enter the Grade:");
				pst.setDouble(4, sc.nextDouble());;
				
				pst.addBatch();
			}
			pst.executeBatch();
			c.close();
			System.out.println("created successfully!");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
public static void enrollmentUpdate(Connection c) {
		
			try {
//				Connection c=ConnectionPool.receive();
				String updategrade="update enrollments set grade=? where id=?";
				PreparedStatement pst=c.prepareStatement(updategrade);
				
				System.out.println("Enter the id :");
				pst.setInt(2, sc.nextInt());
				
				System.out.println("Enter the grade you want to update:");
				pst.setDouble(1, sc.nextDouble());
				
				pst.addBatch();
				pst.executeBatch();
				c.close();
				System.out.println("grade Updated Successfully!");
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
			
	}
	
	public static void enrollmentDelete(Connection c) {
		
		String delete="delete from enrollments where id=?";
		try {
//			Connection c=ConnectionPool.receive();
			PreparedStatement pst=c.prepareStatement(delete);
			System.out.println("Enter the id:");
			pst.setInt(1, sc.nextInt());
			
			pst.execute();
			
			c.close();
			System.out.println("Enrollments Deleted Successfully!");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void enrollmentFetch(Connection c) {
		String fetch="select * from enrollments";
		try {
//			Connection c=ConnectionPool.receive();
			Statement st=c.createStatement();
			
			ResultSet r=st.executeQuery(fetch);
			
			while(r.next()) {
				System.out.println(r.getInt("id"));
				System.out.println(r.getInt("student_id"));
				System.out.println(r.getInt("course_id"));
				System.out.println(r.getDouble("grade"));
				System.out.println("----------------");
			}
			c.close();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void viewGrade(Connection c) {
		String grade="select grade from enrollments";
		try {
//			Connection c=ConnectionPool.receive();
			Statement st=c.createStatement();
			
			ResultSet r=st.executeQuery(grade);
			
			while(r.next()) {
				System.out.println(r.getDouble("grade"));
				System.out.println("----------------");
			}
			c.close();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		Connection c=ConnectionPool.receive();
		
		System.out.println("Add a Enrollments , Update a Grade , Delete a Enrollments , Fetch the Enrollments :");
		String select=sc.next();
		switch(select) {
		case "add":
			enrollmentCreate(c);
			break;
		case "update":
			enrollmentUpdate(c);
			break;
		case "delete":
			enrollmentDelete(c);
			break;
		case "fetch":
			enrollmentFetch(c);
			break;
		default:
			System.out.println("Not found please try again!");
			break;
		}
	}
}

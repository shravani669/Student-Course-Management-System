package StoredProcedures;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;
import ConnectionPool.ConnectionPool;

public class StoredProcedure {
	
	static Scanner sc=new Scanner(System.in);
	
	public static void assignGrade(Connection c) {
		try {
//			Connection c=ConnectionPool.receive();
			CallableStatement cst=c.prepareCall("CALL assign_grade(?, ?, ?)");
			
			System.out.println("Enter student_id");
			cst.setInt(1, sc.nextInt());
			
			System.out.println("Enter course_id");
			cst.setInt(2, sc.nextInt());
			
			System.out.println("Enter grade");
			cst.setDouble(3, sc.nextDouble());
			
			cst.executeUpdate();
			c.close();
			System.out.println("updated");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		Connection c=ConnectionPool.receive();
		assignGrade(c);
	}
}

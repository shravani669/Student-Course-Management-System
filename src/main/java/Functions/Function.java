package Functions;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import ConnectionPool.ConnectionPool;

public class Function {
	static Scanner sc=new Scanner(System.in);
	
	public static void getAvg(Connection c) {
		try {
//			Connection c=ConnectionPool.receive();
			CallableStatement cst=c.prepareCall("SELECT get_student_avg(?)");
			
			System.out.println("Enter student_id:");
			cst.setInt(1, sc.nextInt());
			
			ResultSet rs=cst.executeQuery();
			rs.next();
			int res=rs.getInt(1);
			System.out.println(res);
			
			c.close();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		Connection c=ConnectionPool.receive();
		getAvg(c);
	}
}

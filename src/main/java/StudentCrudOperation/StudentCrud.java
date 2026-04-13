package StudentCrudOperation;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import ConnectionPool.ConnectionPool;

public class StudentCrud {
	static Scanner sc=new Scanner(System.in);
	
	
	public static void studentCreate(Connection c) {
		try {
//			Connection c=ConnectionPool.receive();
			String insert="insert into students values(?,?,?,?)";
			PreparedStatement pst=c.prepareStatement(insert);
			System.out.println("Enter how many students you are registering:");
			int count=sc.nextInt();
			for(int i=1;i<=count;i++) {
				System.out.println("Ented the ID:");
				pst.setInt(1, sc.nextInt());
				
				System.out.println("Enter the Name:");
				pst.setString(2,sc.next());
				
				System.out.println("Enter the Email:");
				pst.setString(3, sc.next());
				
				System.out.println("Enter the Date of Birth:");
				pst.setString(4, sc.next());
				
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
	
	public static void studentUpdate(Connection c) {
		
		System.out.println("Enter what you want to update:");
		String input=sc.next();
		switch(input) {
		case "name":
			String updatename="update students set name=? where id=?";
			try {
//				Connection c=ConnectionPool.receive();
				PreparedStatement pst=c.prepareStatement(updatename);
				System.out.println("Enter the id:");
				pst.setInt(2, sc.nextInt());
				
				System.out.println("Enter the Updating name:");
				pst.setString(1, sc.next());
				
				pst.addBatch();
				
				pst.executeBatch();
				c.close();
				System.out.println("name Updated successfully!");
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
			break;
		case "email":
			String updateemail="update students set email=? where id=?";
			try {
//				Connection c=ConnectionPool.receive();
				PreparedStatement pst=c.prepareStatement(updateemail);
				System.out.println("Enter the id:");
				pst.setInt(2, sc.nextInt());
				
				System.out.println("Enter the Updating email:");
				pst.setString(1, sc.next());
				
				pst.addBatch();
				
				pst.executeBatch();
				c.close();
				System.out.println("email Updated successfully!");
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
			break;
		case "dob":
			String updatedob="update students set dob=? where id=?";
			try {
//				Connection c=ConnectionPool.receive();
				PreparedStatement pst=c.prepareStatement(updatedob);
				System.out.println("Enter the id:");
				pst.setInt(2, sc.nextInt());
				
				System.out.println("Enter the Updating dob:");
				pst.setString(1, sc.next());
				
				pst.addBatch();
				
				pst.executeBatch();
				c.close();
				System.out.println("dob Updated successfully!");
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
			break;
		default:
			System.out.println("No sutable Choise is found!  Please try  againS");
		}
		
	}
	
	public static void studentDelete(Connection c) {
		String delete="delete from students where id=?";
		try {
//			Connection c=ConnectionPool.receive();
			PreparedStatement pst=c.prepareStatement(delete);
			System.out.println("Enter the id:");
			pst.setInt(1, sc.nextInt());
			
			pst.execute();
			
			c.close();
			System.out.println("Student Deleted Successfully!");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void studentFetch(Connection c) {
		String fetch="select * from students";
		try {
//			Connection c=ConnectionPool.receive();
			Statement st=c.createStatement();
			
			ResultSet r=st.executeQuery(fetch);
			
			while(r.next()) {
				System.out.println(r.getInt(1));
				System.out.println(r.getString("name"));
				System.out.println(r.getString("email"));
				System.out.println(r.getString("dob"));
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
		
		System.out.println("select what operation you want to perform like create , update , delete , fetch");
		String select=sc.next();
		switch(select) {
		case "create":
			studentCreate(c);
			break;
		case "update":
			studentUpdate(c);
			break;
		case "delete":
			studentDelete(c);
			break;
		case "fetch":
			studentFetch(c);
			break;
		default:
			System.out.println("Not result Found");
		}
	}
}

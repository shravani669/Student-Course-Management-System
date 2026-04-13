package CourseCrudOperation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import ConnectionPool.ConnectionPool;

public class CourseCrud {
	
	static Scanner sc=new Scanner(System.in);
	
	public static void courseCreate(Connection c) {
		try {
//			Connection c=ConnectionPool.receive();
			String insert="insert into courses values(?,?,?)";
			PreparedStatement pst=c.prepareStatement(insert);
			System.out.println("Enter how many Courses you want to add:");
			int count=sc.nextInt();
			
			for(int i=1;i<=count;i++) {
				System.out.println("Enter the id:");
				pst.setInt(1, sc.nextInt());
				
				System.out.println("Enter the Course Name:");
				pst.setString(2, sc.next());
				
				System.out.println("Enter the Credits:");
				pst.setInt(3, sc.nextInt());
				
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
	
	public static void courseUpdate(Connection c) {
		
		System.out.println("select what you want to Update like name or credits:");
		String choose=sc.next();
		switch(choose) {
		case "name":
			try {
//				Connection c=ConnectionPool.receive();
				String updatename="update courses set name=? where id=?";
				PreparedStatement pst=c.prepareStatement(updatename);
				
				System.out.println("Enter the id :");
				pst.setInt(2, sc.nextInt());
				
				System.out.println("Enter the name you want to update:");
				pst.setString(1, sc.next());
				
				pst.addBatch();
				pst.executeBatch();
				c.close();
				System.out.println("Name Updated Successfully!");
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
			break;
		case "credits":
			try {
//				Connection c=ConnectionPool.receive();
				String updatename="update courses set credits=? where id=?";
				PreparedStatement pst=c.prepareStatement(updatename);
				
				System.out.println("Enter the id :");
				pst.setInt(2, sc.nextInt());
				
				System.out.println("Enter the credits you want to update:");
				pst.setInt(1, sc.nextInt());
				
				pst.addBatch();
				pst.executeBatch();
				c.close();
				System.out.println("Credits Updated Successfully!");
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
			break;
		default:
			System.out.println("No Matching Result Found Please Try Again!");
			break;
		}
	}
	
	public static void courseDelete(Connection c) {
		
		String delete="delete from courses where id=?";
		try {
//			Connection c=ConnectionPool.receive();
			PreparedStatement pst=c.prepareStatement(delete);
			System.out.println("Enter the id:");
			pst.setInt(1, sc.nextInt());
			
			pst.execute();
			
			c.close();
			System.out.println("Course Deleted Successfully!");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void courseFetch(Connection c) {
		String fetch="select * from courses";
		try {
//			Connection c=ConnectionPool.receive();
			
			Statement st=c.createStatement();
			
			ResultSet r=st.executeQuery(fetch);
			
			while(r.next()) {
				System.out.println(r.getInt("id"));
				System.out.println(r.getString("name"));
				System.out.println(r.getString("credits"));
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
		
		System.out.println("Add a course , Update a Course , Delete a Course , Fetch the Courses :");
		String select=sc.next();
		switch(select) {
		case "add":
			courseCreate(c);
			break;
		case "update":
			courseUpdate(c);
			break;
		case "delete":
			courseDelete(c);
			break;
		case "fetch":
			courseFetch(c);
			break;
		default:
			System.out.println("Not found please try again!");
			break;
		}
	}
}

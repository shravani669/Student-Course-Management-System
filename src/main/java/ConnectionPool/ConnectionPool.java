package ConnectionPool;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Scanner;

import org.postgresql.Driver;

public class ConnectionPool {
	private static Scanner sc=new Scanner(System.in);
	private static List<Connection> list=new ArrayList<Connection>();
	private static final int size=5;
	private static String url="jdbc:postgresql://localhost:5432/studentdb";
	private static String user="postgres";
	private static String password="root";
	private static int choose;
	
	static {
		System.out.println("Choose 1 for Loading 2 for Registoring:");
		 choose=sc.nextInt();
		
		for(int i=1;i<=size;i++) {
			Connection c=create();
			list.add(c);
		}
	}
	
	public static Connection create() {
		Connection c=null;
		
		switch(choose) {
		case 1:
			try {
				Class.forName("org.postgresql.Driver");
				c=DriverManager.getConnection(url,user,password);
			}
			catch(ClassNotFoundException e) {
				e.printStackTrace();
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
			break;
		case 2:
			try {
				Driver d=new Driver();
				DriverManager.registerDriver(d);
				FileInputStream file=new FileInputStream("data.properties");
				Properties p=new Properties();
				p.load(file);
				c=DriverManager.getConnection(url,p);
				
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
			catch(FileNotFoundException e) {
				e.printStackTrace();
			}
			catch(IOException e) {
				e.printStackTrace();
			}
			break;
		default:
			System.out.println("Sorry No Sutable Options are Found Try Again!");
			break;
		}
		return c;
	}
	
	public static Connection receive() {
		Connection c=null;
		if(!list.isEmpty()) {
			c=list.remove(0);
		}
		else {
			
			c=create();
		}
		return c;
	}
	
	public static void put(Connection c) {
		if(list.size()<=size) {
			list.add(c);
		}
		else {
			try {
				c.close();
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
		}
	}
	
}

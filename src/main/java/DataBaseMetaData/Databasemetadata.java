package DataBaseMetaData;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;

import ConnectionPool.ConnectionPool;

public class Databasemetadata {
	
	public static void dbmetadata(Connection c){
		try {
//			Connection c=ConnectionPool.receive();
			DatabaseMetaData d=c.getMetaData();
			System.out.println(d.getDatabaseProductName());
			System.out.println(d.getDatabaseProductVersion());
			System.out.println(d.getDriverVersion());
			System.out.println("Available Tables:");
			ResultSet rs=d.getTables(null, null, "%", new String[] {"TABLE"});
			while(rs.next()) {
				System.out.println(rs.getString(3));
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		Connection c=ConnectionPool.receive();
		dbmetadata(c);
	}
}

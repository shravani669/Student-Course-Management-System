package ResultSetMetadata;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

import ConnectionPool.ConnectionPool;

public class Resultsetmetadata {
	
	public static void rsmetadata(Connection c) {
		try {
//			Connection c=ConnectionPool.receive();
			String sql="select *from students";
			Statement st=c.createStatement();
			ResultSet rs=st.executeQuery(sql);
			
			ResultSetMetaData r=rs.getMetaData();
			int ColumnCount=r.getColumnCount();
			
			System.out.println(r.getColumnCount());
			
			for(int i=1;i<=ColumnCount;i++) {
				System.out.print(r.getColumnName(i)+"        ");
			}
			System.out.println();
			System.out.println("----------------------------------------");
			
			for(int i=1;i<=ColumnCount;i++) {
				System.out.print(r.getColumnTypeName(i)+"    ");
			}
			System.out.println();
			System.out.println("----------------------------------------");
			
			while(rs.next()) {
				for(int i=1;i<=ColumnCount;i++) {
					System.out.print(rs.getString(i)+"       ");
					
				}
				System.out.println();
				System.out.println("-----------------------------------------");
			}
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		Connection c=ConnectionPool.receive();
		rsmetadata(c);
	}
}

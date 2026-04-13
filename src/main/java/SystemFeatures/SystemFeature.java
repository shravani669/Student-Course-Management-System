package SystemFeatures;

import java.sql.Connection;
import java.util.Scanner;

import ConnectionPool.ConnectionPool;
import DataBaseMetaData.Databasemetadata;
import ResultSetMetadata.Resultsetmetadata;
import StudentCrudOperation.StudentCrud;

public class SystemFeature {
	public static void main(String[] args) {
		Connection c=ConnectionPool.receive();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("                         System Features                         ");
		System.out.println("Batch add students  /  Connection Pooling demo  /  Metadate(DB + Resultset");
		
		System.out.println("Enter :");
		String option=sc.next();
		
		switch(option) {
		case "add students":
			StudentCrud.studentCreate(c);
			break;
		case "demo":
			Connection demo=ConnectionPool.create();
			break;
		case "metadata":
			Databasemetadata.dbmetadata(c);
			Resultsetmetadata.rsmetadata(c);
			break;
		default:
			System.out.println("No Sutable Result Found!");
			break;
		}
	}
}

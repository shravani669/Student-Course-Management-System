package TransactionManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.sql.Types;
import java.util.Scanner;

import ConnectionPool.ConnectionPool;

public class TransactionMangement {
	 static Scanner sc=new Scanner(System.in);
   public static void main(String[] args) {
			try {
				Connection c=ConnectionPool.receive();
				String insert="insert into enrollments values(?,?,?,?)";
				PreparedStatement pst=c.prepareStatement(insert);
				System.out.println("Enter how many Enrollments you want to add:");
				int count=sc.nextInt();
				c.setAutoCommit(false);
				boolean nullGrade = false;
				
				for(int i=1;i<=count;i++) {
					System.out.println("Enter the id:");
					pst.setInt(1, sc.nextInt());
					
					System.out.println("Enter the Student_id:");
					pst.setInt(2, sc.nextInt());
					
					System.out.println("Enter the Course_id:");
					pst.setInt(3, sc.nextInt());
					
					Savepoint sp=c.setSavepoint("sp");
					
					System.out.println("Enter the Grade:");
					double grade=sc.nextDouble();
					 if (grade == -1) {
		                    pst.setNull(4, Types.DOUBLE);
		                    nullGrade = true;
		                } else {
		                    pst.setDouble(4, grade);
		                }

		                pst.addBatch();
				}
				pst.executeBatch();
				
				 if (nullGrade) {
		                c.rollback();
		                System.out.println("please try again grade must be valid");
		            } else {
		                c.commit();
		                System.out.println("Created successfully!");
		            }

		            c.close();
			}
			catch(SQLException e) {
				e.printStackTrace();
			}
}
}

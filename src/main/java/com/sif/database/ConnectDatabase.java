package sif.database;

import java.sql.*;



//here DatabaseInfo class stores your database credentials ,in case you can ignore this and directly use your url,root,password to create connection
public class ConnectDatabase extends DatabaseInfo                       
{
	private static Statement userStmt,productStmt,salesDetailStmt;
	private static Connection con;
	
	public ConnectDatabase()
	{
		createDatabaseConnection();
	}
	private void createDatabaseConnection()
	{
		try
		{
			con = DriverManager.getConnection(getDatabaseUrl(),getDatabaseUser(),getDatabasePassword());
			userStmt = con.createStatement();
			productStmt = con.createStatement();
			salesDetailStmt = con.createStatement();
			
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
	public static Statement getUserStmt()
	{
		return userStmt;
	}
	public static Statement getProductStmt()
	{
		return productStmt;
	}
	public static Statement getSalesDetailStmt()
	{
		return salesDetailStmt;
	}
}
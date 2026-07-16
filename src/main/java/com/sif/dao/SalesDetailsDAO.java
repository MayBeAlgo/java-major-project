package sif.dao;

import java.util.*;
import java.sql.*;
import sif.util.*;
import sif.model.*;
import sif.database.*;

public class SalesDetailsDAO
{
	private ArrayList<String> resultArr ;
	
	ResultSet rs;
	
	//constants
	private final static String tableName = "a_sales_detail";
	private String columnName;
	private String qry;
	private String stockTableName = "a_products";
	int columnAccessIndex = 1;
	
	public ArrayList<String> getAllSalesData(String columnName)
	{
		resultArr = new ArrayList<>();
		try
		{
		   this.columnName = columnName;
		   qry = "select "+columnName+" from "+tableName;
           ResultSet rs = ConnectDatabase.getSalesDetailStmt().executeQuery(qry);
          
           while(rs.next())
		   {
			   resultArr.add(rs.getString(1));
		   }			   
		}
		catch(Exception e1)
		{
			e1.printStackTrace();
		}
		return resultArr;
		
		}
	
	public ArrayList<String> getJoinedColumn(String foreignKey,String joinedColumn)
	{
		resultArr = new ArrayList<>();
			try
		{
		   qry = "select si."+joinedColumn+" from "+tableName+" sd join "+stockTableName+" si on sd."+foreignKey+" = si."+foreignKey;
           ResultSet rs = ConnectDatabase.getSalesDetailStmt().executeQuery(qry);
          
           while(rs.next())
		   {
			   resultArr.add(rs.getString(1));
		   }			   
		}
		catch(Exception e1)
		{
			e1.printStackTrace();
		}
		return resultArr;
		
		}
}
	
	
package sif.dao;

import java.util.*;
import java.sql.*;
import sif.util.*;
import sif.model.*;
import sif.database.*;


public class ProductsDAO
{
	private ArrayList<String> resultArr;

	//constants
	private final static String tableName = "a_products";
	String columnName;
	String qry;
	
	public ArrayList<String> getAllProductData(String columnName)
	{		
	
		try
		{
			resultArr = new ArrayList<>();
		 this.columnName = columnName;
		 qry = "select "+columnName+" from "+tableName;
	    ResultSet rs = ConnectDatabase.getProductStmt().executeQuery(qry);
		
		while(rs.next())
		{
			resultArr.add(rs.getString(columnName));
		}
		
		}
		catch(Exception e1)
		{
			e1.printStackTrace();
		}
		System.out.println(columnName);
		System.out.println(resultArr);
		
       return resultArr;		
	}
	public ArrayList<String> getTotalPurchases()
	{	
		try
		{
		resultArr = new ArrayList<>();
	   ResultSet rs = ConnectDatabase.getProductStmt().executeQuery("select purchase_price * stock_quantity as total_purchases from "+tableName);
		 while(rs.next())
		{
			 resultArr.add(rs.getString("total_purchases"));
		}
		}
		catch(Exception e3)
		{
			e3.printStackTrace();
		}
       return resultArr;			
	}
	/*public String[] getProductID()
	{
		try
	{
	    rsProductId = ConnectDatabase.getProductStmt().executeQuery("select product_id from "+tableName);
		int i = 0;
         while(rsProductId.next())
		 {
			productIDArr[i] = rsProductId.getString("product_id");
			i++;
		}
	}
		catch(Exception e2)
		{
			e2.printStackTrace();
		}
       return productIDArr;			
	}
	public String[] getStockQuantity()
	{
		try
		{
			int i = 0;
	    rsStockQuantity = ConnectDatabase.getProductStmt().executeQuery("select stock_quantity from "+tableName);
         while(rsStockQuantity.next())
		{
			stockQuantityArr[i] = rsStockQuantity.getString("stock_quantity");
			i++;
		}
		}
		catch(Exception e4)
		{
			e4.printStackTrace();
		}
       return stockQuantityArr;			
	}
	
	public String[] getProductCategory()
	{
		try
		{
			int i = 0;
	    rsCategory = ConnectDatabase.getProductStmt().executeQuery("select category from "+tableName);
         while(rsCategory.next())
		{
			categoryArr[i] = rsCategory.getString("Category");
			i++;
		}
		}
		catch(Exception e5)
		{
			e5.printStackTrace();
		}
       return categoryArr;			
	}
	
	public String[] getProductDescription()
	{
		try
		{
			int i = 0;
	    rsDescription = ConnectDatabase.getProductStmt().executeQuery("select description from "+tableName);
         while(rsDescription.next())
		{
			descriptionArr[i] = rsDescription.getString("description");
			i++;
		}
		}
		catch(Exception e6)
		{
			e6.printStackTrace();
		}
       return descriptionArr;			
	}
	*/
	
}
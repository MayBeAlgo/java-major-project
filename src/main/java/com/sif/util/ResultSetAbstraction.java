package sif.util;

import java.sql.*;
import java.util.*;
import sif.database.ConnectDatabase;

public class ResultSetAbstraction 
{
    ResultSet rsFields,rsEntries;
    int columnCountFields,columnCountEntries;
    String tableName; 	
	ArrayList<String> saveFieldInfo,saveEntries;
	HashMap<String,List<String>> savedTableRecord = new HashMap<>();
	HashMap<String,List<String>> savedTableInfo = new HashMap<>();
	String[] columnSequence = {"Field","type","null","key","default","extra"};
	String url;
	String user;
	String password;
	String tableFieldInfo;
	String tableEntries;
	int entryCount= 1;
	int idIndex = 1;
	int columnCount = 1;
	
  /* public Map<String,List<String>> runQuery(String qry,Statement stmt)
   {
	   try
	   {   
		   rs = stmt.executeQuery(qry);
		
           meta = rs.getMetaData();
           columnCount = meta.getColumnCount(); 
		while(rs.next())
		   {
			   saveData();
		   }
	   }
	   catch(Exception e)
	   {
		   System.out.println(e);
	   }
	   
	   return savedTable;
   }
   private void saveData()
   {
	    saveResultSetData = new ArrayList<>();
	   try
	   {
	    for(int i = 1 ; i<=columnCount ; i++)
		   {
			   if(!rs.isAfterLast())
			   {
			   saveResultSetData.add(rs.getString(i));
			   //System.out.println(rs.getString(i));
			   }
		   }
		   savedTable.put("Entry"+entryCount,saveResultSetData);
		   entryCount++;
       }
	   catch(Exception e1)
	   {
		   System.out.println(e1);
	   }
   }*/
   /*public ResultSetAbstraction(String tableName)
	{
		this.tableName = tableName;
		
		
		 url = "jdbc:mysql://localhost:3306/test";
	     String user = "root";
	     String password = "Man02@09be";
	   try
	   {
		   conn = DriverManager.getConnection(url,user,password);
		   stmt1 = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
		   stmt2 = conn.createStatement();
	   }	
       catch(Exception e1)
	   {
		   System.out.println(e1);
	   }	   
	}*/
	
	public void setTableName(String tableName)
	{
		this.tableName = tableName;
	}
   public Map<String,List<String>> getTableInfo()
   {
	   
	     tableFieldInfo = "desc "+tableName;
	   try
	   {   
		   rsFields = ConnectDatabase.getUserStmt().executeQuery(tableFieldInfo);
		   
           columnCountFields = rsFields.getMetaData().getColumnCount(); 
		   
		    saveFieldData();
	   }
	   
	   catch(Exception e2)
	   {
		   System.out.println(e2);
	   }
	   
	   return savedTableInfo;
   }
   
   public Map<String,List<String>> getTableRecords()
   {
	     tableEntries = "select*from "+tableName;
	   try
	   {   
		   rsEntries = ConnectDatabase.getUserStmt().executeQuery(tableEntries);
		   
		   columnCountEntries = rsEntries.getMetaData().getColumnCount(); 
		
		   while(rsEntries.next())
		   {
			   saveEntriesData();
		   }
	   }
	   
	   catch(Exception e3)
	   {
		   System.out.println(e3);
	   }
	   
	   return savedTableRecord;
   }
   
   private void saveFieldData()
   {
      try
	  {
		  for(int i = 1 ; i<=columnCountFields ; i++)
		  {
			  saveFieldInfo = new ArrayList<>();

			  rsFields.beforeFirst();
			  while(rsFields.next())
			  {
				  saveFieldInfo.add(rsFields.getString(i));
			  }
		  savedTableInfo.put(columnSequence[i-1],saveFieldInfo);
			  
		  }
		 
	  }
	  
	  catch(Exception e4)
	  {
		  System.out.println("field loop error");
		  System.out.println(e4);
	  }
   }
   
    private void saveEntriesData()
   {
	    saveEntries = new ArrayList<>();
		
	   try
	   {
	    for(int i = 1 ; i<=columnCountEntries ; i++)
		   {
			   
			   saveEntries.add(rsEntries.getString(i));
		
		   }
		   
		   savedTableRecord.put(rsEntries.getString(idIndex),saveEntries);
		   entryCount++;
       }
	   
	   catch(Exception e5)
	   {
		   System.out.println(e5);
	   }
   }
}




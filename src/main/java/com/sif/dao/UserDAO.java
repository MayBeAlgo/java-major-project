package sif.dao;

import java.util.*;
import java.sql.*;
import sif.util.*;
import sif.model.*;

public class UserDAO
{
	private Map<String,List<String>> retrivedData;
	private List<String> userRecord;
	ResultSetAbstraction rsa = new ResultSetAbstraction();
	
	private static final String userTableName = "a_user_details";
	private static final int usernameIndex = 2;
	private static final int userroleIndex = 3;
	private static final int userIdIndex = 0;
	private static final int passwordIndex = 1;
	
	private static boolean recordFound=false;
	
	public boolean loginInfo(User user)
	{
		clearMap();
		getUserInfo(user);
		return recordFound;
	}
	private void clearMap()
	{
		if(retrivedData!=null)
		{
		retrivedData.clear();
		}
	}
	private void getUserInfo(User user)
	{
		try
		{
		rsa.setTableName(userTableName);
		retrivedData = rsa.getTableRecords();
		System.out.println(retrivedData.get(user.getID()));
		userRecord = retrivedData.get(user.getID());
		if(userRecord.get(userIdIndex).equals(user.getID()) && userRecord.get(passwordIndex).equals(user.getPassword()))
		{
		user.setName(userRecord.get(usernameIndex));
		user.setRole(userRecord.get(userroleIndex));
		recordFound = true;
		}
		else
		{
			recordFound = false;
		}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
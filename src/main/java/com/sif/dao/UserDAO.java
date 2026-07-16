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
	
	private static final String userTableName = "login_credentials";
	private static final int usernameIndex = 2;
	private static final int userroleIndex = 3;
	private static boolean recordFound;
	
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
	private boolean getUserInfo(User user)
	{
		try
		{
		rsa.setTableName(userTableName);
		retrivedData = rsa.getTableRecords();
		System.out.println(retrivedData.get(user.getID()));
		userRecord = retrivedData.get(user.getID());
		if(userRecord!=null)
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
		return recordFound;
	}
}
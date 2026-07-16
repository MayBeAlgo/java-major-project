package sif.model;

public class User
{
    private String userID;
	private String userPassword;
	private String userName;
	private String userRole;
	
	//getters
	public String getID()
	{
		return userID;
	}
	public String getName()
	{
        return userName;		
	}
	public String getPassword()
	{
		return userPassword;
	}
	public String getRole()
	{
		return userRole;
	}
	
	//setters
	public void setID(String id)
	{
		userID = id;
	}
	public void setName(String name)
	{
		userName = name;
	}
	public void setPassword(String password)
	{
		userPassword = password;
	}
	public void setRole(String role)
	{
		userRole = role;
	}
   	
}
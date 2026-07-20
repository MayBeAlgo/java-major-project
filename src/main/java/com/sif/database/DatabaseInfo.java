package sif.database;

public class DatabaseInfo
{
	private static final String url = "jdbc:mysql://localhost:3306/test";
	private final String user = "root";
	private final String password = "Man02@09be";
	
	public String getDatabaseUrl()
	{
		return url;
	}
	public String getDatabaseUser()
	{
		return user;
	}public String getDatabasePassword()
	{
		return password;
	}
}
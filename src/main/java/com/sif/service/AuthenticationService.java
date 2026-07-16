package sif.services;

import sif.model.*;
import sif.dao.*;

public class AuthenticationService
{
	private UserDAO ud = new UserDAO();
	
	public boolean checkLogin(User user)
	{
	    return ud.loginInfo(user);
	}
}
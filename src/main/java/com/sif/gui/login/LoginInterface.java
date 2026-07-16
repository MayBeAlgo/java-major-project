package sif.gui;

import java.awt.*;
import javax.swing.*;
import swingitems.GetComponents;

public class LoginInterface
{
   JLabel loginIdLbl,loginPassLbl;
   JTextField loginIdFld;
   JPasswordField loginPassFld;
   JButton loginBtn;
   JLabel createAccountLbl;
   GetComponents gp = new GetComponents();
   
    public LoginInterface()
	{
		createLoginInterface();
	}
	private void createLoginInterface()
	{
		loginIdLbl = gp.createLabel("login ID : ",16);
		loginPassLbl = gp.createLabel("Password : ",16);
		createAccountLbl = gp.createLabel("Create Account",11);
		
		loginIdFld = gp.createTextField("");
		loginPassFld = gp.createPasswordField("");
		
		
		loginBtn = gp.createButton("LOG IN",Color.cyan,15);
		
	}
}
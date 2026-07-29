package sif.gui;

import swingitems.GetContainers;
import swingitems.GetComponents;
import sif.gui.LoginInterface;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import sif.services.*;
import sif.model.*;
import sif.gui.*;

public class MainWindow extends LoginInterface implements ActionListener
{
	GetComponents gp = new GetComponents();
	GetContainers gc = new GetContainers();
	
	String windowName = "User Dashboard";
	int FRAME_WIDTH = 1440;
	int FRAME_HEIGHT = 900;
	int X=0;
	int Y=0;
	int FRAME_DIV = 480;
	int verticalGap = 50;
	int horizontalGap = 50;
	int COMP_WDTH = 200;
	int COMP_HGHT = 32;
	
	//Components
	JFrame mainDashBoard;
	JLabel mainLabel;
	JLabel loginOptionsLbl;
	JButton proceedBtn;
	JComboBox<String> loginRolesCB;
	String[] rolesArr = {"Manager","Admin","Sales Manager"};
	
	//services and model
	AuthenticationService authService = new AuthenticationService();
    User user = new User();
	
	public MainWindow()
	{
		createMainFrame();
	}
	
    private void createMainFrame()
    {
	  mainDashBoard = gc.getFrame(windowName,FRAME_WIDTH,FRAME_HEIGHT);
	  addComponents();
	  addListeners();
	  mainDashBoard.setVisible(true);
	 
    }
	private void addComponents()
	{
		mainLabel = gp.createLabel("Welcome to SIF Manager",40);
		mainLabel.setBounds(FRAME_DIV+40,verticalGap,FRAME_DIV*2,50);
		
		loginOptionsLbl = gp.createLabel("Login Options: ",16);
		loginOptionsLbl.setBounds(FRAME_DIV,mainLabel.getY()+verticalGap*2,COMP_WDTH,COMP_HGHT);
		
		loginRolesCB = gp.createComboBox(rolesArr);
		loginRolesCB.setBounds(loginOptionsLbl.getX()+150,loginOptionsLbl.getY(),COMP_WDTH,COMP_HGHT);
		
		proceedBtn = gp.createButton("PROCEED",Color.red,15);
		proceedBtn.setBounds(loginOptionsLbl.getX(),loginOptionsLbl.getY()+verticalGap,COMP_WDTH,COMP_HGHT);
		
		
		mainDashBoard.add(mainLabel);
        mainDashBoard.add(loginOptionsLbl);
		mainDashBoard.add(loginRolesCB);
		mainDashBoard.add(proceedBtn);
	}
	private void showLoginInterface()
	{
		//using parent class's elements
		loginIdLbl.setBounds(loginOptionsLbl.getX(),proceedBtn.getY()+verticalGap*2,COMP_WDTH,COMP_HGHT);
		loginPassLbl.setBounds(loginIdLbl.getX(),loginIdLbl.getY()+verticalGap,COMP_WDTH,COMP_HGHT);
		loginIdFld.setBounds(loginIdLbl.getX()+COMP_WDTH,loginIdLbl.getY(),COMP_WDTH,COMP_HGHT);
		loginPassFld.setBounds(loginIdFld.getX(),loginPassLbl.getY(),COMP_WDTH,COMP_HGHT);
		loginBtn.setBounds(loginIdLbl.getX(),loginPassLbl.getY()+verticalGap,COMP_WDTH,COMP_HGHT);
		
		mainDashBoard.add(loginIdLbl);
		mainDashBoard.add(loginPassLbl);
		mainDashBoard.add(loginIdFld);
		mainDashBoard.add(loginPassFld);
		mainDashBoard.add(loginBtn);
		
		mainDashBoard.revalidate();
		mainDashBoard.repaint();
		//mainDashBoard.
	}
	public void actionPerformed(ActionEvent e)
	{
		if(e.getActionCommand().equals("PROCEED"))
		{
			new AdminWindow();
			showLoginInterface();
		}
		if(e.getActionCommand().equals("LOG IN"))
		{
			try
			{
			user.setID(loginIdFld.getText());
			user.setPassword(new String(loginPassFld.getPassword()));
			//debug:System.out.println(user.getID());
			
			//returns true if user found
			if(authService.checkLogin(user))
			{
				//JOptionPane.showMessageDialog(null,"User found :"+user.getName());
				new AdminWindow();
			}
			else
			{
				JOptionPane.showMessageDialog(null,"incorrect id or password !!,enter valid info");
			}
			}catch(Exception e3)
			{
				e3.printStackTrace();
			}
		}
	}
	private void addListeners()
	{
		proceedBtn.addActionListener(this);
		loginBtn.addActionListener(this);
	}
	
     
}
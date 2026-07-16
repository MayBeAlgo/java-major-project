package sif.gui;

import swingitems.*;
import sif.gui.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import sif.model.*;

public class UserManagementModule 
{
	AdminWindow ad ;
	
	GetContainers gc = new GetContainers();
	
	JInternalFrame userManagementWindow;
	int iFrameWidth = 1400;
	int iFrameHeight = 900;
	final int smallGap = 32;
	final int bigGap = 64;
	final int COMP_WDTH = 150;
	final int COMP_HGHT = 32;
	
	//option items
	JButton createUserBtn,editUserBtn,resetPasswordBtn;
	JPanel selectedOptionPanel;
	
	public UserManagementModule(AdminWindow ad)
	{
		this.ad=ad;
		createInternalFrame();
	}
	private void createInternalFrame()
	{
	  userManagementWindow = gc.getInternalFrame("User Management",ad.desktopPane.getWidth(),iFrameHeight);
	  uerManagementWindow.setVisible(true);
	  ad.desktopPane.add(UserManagementWindow);
	  
	  selectedOptionPanel = gc.getPanel(Color.gray);
	  selectedOptionPanel.setBounds(userManagementWindow.getX()+bigGap*3,userManagementWindow.getY(),userManagementWindow.getWidth()-userManagementWindow.getX()+bigGap*3,userManagementWindow.getHeight());
	  
	  userManagementWindow.add(selectedOptionPanel);
	}
}
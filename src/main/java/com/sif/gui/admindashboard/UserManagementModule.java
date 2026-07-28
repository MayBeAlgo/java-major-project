package sif.gui;

import swingitems.*;
import sif.gui.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import sif.model.*;
import sif.records.*;

public class UserManagementModule implements ActionListener
{
	AdminWindow ad ;
	
	GetContainers gc = new GetContainers();
	GetComponents gp = new GetComponents();
	
	JInternalFrame userManagementWindow;
	
	final int iFrameWidth = 1400;
    final int iFrameHeight = 900;
	final int smallGap = 32;
	final int bigGap = 64;
	final int COMP_WDTH = 150;
	final int COMP_HGHT = 32;
	final int labelSize = 13;
	
	//option items
	JButton userOptionsBtn,resetPasswordBtn,resetBtn;
	JLabel enterUserIdLabel,enterNewPasswordLabel,confirmNewPasswordLabel;
	JTextField userIdField,newPasswordField,confirmPasswordField;
	
	JPanel selectedOptionPanel;
	
	UserRecords userRec = new UserRecords();
	
	public UserManagementModule(AdminWindow ad)
	{
		this.ad=ad;
		createInternalFrame();
		controlOperations();
	}
	private void createInternalFrame()
	{
	  userManagementWindow = gc.getInternalFrame("User Management",ad.desktopPane.getWidth(),iFrameHeight);
	  userManagementWindow.setVisible(true);
	  
	  ad.desktopPane.add(userManagementWindow);
	  
	  selectedOptionPanel = gc.getPanel(Color.gray);
	  selectedOptionPanel.setBounds(userManagementWindow.getX()+bigGap*3,userManagementWindow.getY(),userManagementWindow.getWidth()-userManagementWindow.getX()+bigGap*3,userManagementWindow.getHeight());
	  
	  userManagementWindow.add(selectedOptionPanel);
	  
	  addOptions();
	}
	
	private void addOptions()
	{
		//create buttons
	   userOptionsBtn = gp.createButton("User Options",Color.darkGray,16);
       userOptionsBtn.setForeground(Color.white);

       resetPasswordBtn = gp.createButton("Reset Password",Color.darkGray,16);
       resetPasswordBtn.setForeground(Color.white);	 
       //for now we keep the reset password button disabled
       resetPasswordBtn.setEnabled(false);	   

       //setting the bounds
       userOptionsBtn.setBounds(userManagementWindow.getX()+smallGap,userManagementWindow.getY()+smallGap,COMP_WDTH,COMP_HGHT);
	   resetPasswordBtn.setBounds(userOptionsBtn.getX(),userOptionsBtn.getY()+smallGap,COMP_WDTH,COMP_HGHT);	

       //adding to panel
	   userManagementWindow.add(userOptionsBtn);
	   userManagementWindow.add(resetPasswordBtn);
	}
	
	
	public void showOnFront()
	{
	  try
	  {
	  userManagementWindow.setSelected(true);   //focus
	  }
	  catch(Exception e)
	  {
		  e.printStackTrace();
	  }
	  userManagementWindow.toFront();
	}
	
	//get internal frame object instance 
	public JInternalFrame getInternalFrame()
	{
		return userManagementWindow;
	}
	
	//Event Handling
	public void actionPerformed(ActionEvent e)
	{
	  String actionMssg = e.getActionCommand();
      if(actionMssg.equals("User Options"))
	  {
		  clearOptionPanel();
		  userOptionsResponse();
	  }	
      else if(actionMssg.equals("Reset Password"))
	  {
		  resetPasswordResponse();
	  }		  
	}
	
	//clear panel
	private void clearOptionPanel()
	{
		selectedOptionPanel.removeAll();
	}
	//response to actions 
	private void userOptionsResponse()
	{
		userRec.addFormToPanel(selectedOptionPanel);
		userManagementWindow.repaint();
		userManagementWindow.revalidate();
	}
	private void resetPasswordResponse()
	{
	   showResetPasswordInterface();
	   
	   
	}
	private void showResetPasswordInterface()
	{
		//labels and respective fields
		enterUserIdLabel = gp.createLabel("Enter ID :",labelSize);userIdField = gp.createTextField("");
		enterNewPasswordLabel = gp.createLabel("New Password:",labelSize);newPasswordField= gp.createTextField("");
		confirmNewPasswordLabel = gp.createLabel("Confirm Password:",labelSize);confirmPasswordField= gp.createTextField("");
		resetBtn = gp.createButton("Reset",Color.lightGray,16);
		resetBtn.setForeground(Color.white);
		
		
		//set Bounds
		enterUserIdLabel.setBounds(bigGap*3,bigGap*3,COMP_WDTH,COMP_HGHT);
		userIdField.setBounds(enterUserIdLabel.getWidth()+smallGap,enterUserIdLabel.getY(),COMP_WDTH,COMP_HGHT);
		
        enterNewPasswordLabel.setBounds(enterUserIdLabel.getX(),enterUserIdLabel.getY()+smallGap,COMP_WDTH,COMP_HGHT);
		newPasswordField.setBounds(userIdField.getX(),enterNewPasswordLabel.getY(),COMP_WDTH,COMP_HGHT);
		
		confirmNewPasswordLabel.setBounds(enterUserIdLabel.getX(),enterNewPasswordLabel.getY()+smallGap,COMP_WDTH,COMP_HGHT);
		confirmPasswordField.setBounds(userIdField.getX(),confirmNewPasswordLabel.getY(),COMP_WDTH,COMP_HGHT);
		
		resetBtn.setBounds(confirmNewPasswordLabel.getX(),enterNewPasswordLabel.getY()+bigGap,COMP_WDTH,COMP_HGHT);
		
		selectedOptionPanel.add(enterUserIdLabel);
		selectedOptionPanel.add(userIdField);
		selectedOptionPanel.add(enterNewPasswordLabel);
		selectedOptionPanel.add(newPasswordField);
		selectedOptionPanel.add(confirmNewPasswordLabel);
		selectedOptionPanel.add(confirmPasswordField);
		selectedOptionPanel.add(resetBtn);
		
	}
   
   
	private void controlOperations()
	{
		userOptionsBtn.addActionListener(this);
		resetPasswordBtn.addActionListener(this);
	}
}
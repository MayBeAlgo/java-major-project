package sif.gui;

import swingitems.GetContainers;
import swingitems.GetComponents;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import sif.services.*;
import sif.model.*;

public class UserWindowTemplate
{
	GetComponents gp = new GetComponents();
	GetContainers gc = new GetContainers();
	
	String windowName;
	int FRAME_WIDTH = 1520;
	int FRAME_HEIGHT = 800;
	int FEATURE_PANEL_WIDTH = 300 ;
	int CONTROL_PANEL_HEIGHT = 100;
	int X=0;
	int Y=0;
	int FRAME_DIV = 480;
	
	//components and containers
	JFrame userDashBoard;
	JPanel featuresPanel,controlPanel,windowBanner;
	
	public UserWindowTemplate(String windowName)
	{
	    this.windowName = windowName;
		createAdminFrame();
	}
	
	private void createAdminFrame()
	{
		userDashBoard = gc.getFrame(windowName,FRAME_WIDTH,FRAME_HEIGHT);
		featuresPanel = gc.getPanel(Color.darkGray);
		controlPanel = gc.getPanel(Color.lightGray);
		windowBanner = gc.getPanel(Color.gray);
		
		//setting panel's position
		featuresPanel.setBounds(X,Y,FEATURE_PANEL_WIDTH,FRAME_HEIGHT);
		windowBanner.setBounds(featuresPanel.getWidth(),Y,FRAME_WIDTH-featuresPanel.getWidth(),CONTROL_PANEL_HEIGHT);
		controlPanel.setBounds(windowBanner.getX(),windowBanner.getHeight(),windowBanner.getWidth(),FRAME_HEIGHT-windowBanner.getHeight());
	}
}
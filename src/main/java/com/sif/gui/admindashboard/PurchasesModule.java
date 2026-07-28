package sif.gui;

import swingitems.*;
import sif.gui.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import sif.model.*;

public class PurchasesModule 
{
	AdminWindow ad ;
	
	GetContainers gc = new GetContainers();
	
	JInternalFrame purchasesWindow;
	int iFrameWidth = 1400;
	int iFrameHeight = 900;
	
	public PurchasesModule(AdminWindow ad)
	{
		this.ad=ad;
		createInternalFrame();
	}
	private void createInternalFrame()
	{
	  purchasesWindow = gc.getInternalFrame("Purchases",ad.desktopPane.getWidth(),iFrameHeight);
	  purchasesWindow.setVisible(true);
	  ad.desktopPane.add(purchasesWindow);
	}
	public JInternalFrame getInternalFrame()
	{
		return purchasesWindow;
	}
	public void showOnFront()
	{
	 try
	  {
	  purchasesWindow.setSelected(true);   //focus
	  }
	  catch(Exception e)
	  {
		  e.printStackTrace();
	  }
	  purchasesWindow.toFront();
	}
	
}
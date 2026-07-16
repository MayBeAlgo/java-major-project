package sif.gui;

import swingitems.*;
import sif.gui.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import sif.model.*;

public class SalesAndTransactionModule 
{
	AdminWindow ad ;
	
	GetContainers gc = new GetContainers();
	
	JInternalFrame salesAndTransactionWindow;
	int iFrameWidth = 1400;
	int iFrameHeight = 900;
	
	public SalesAndTransactionModule(AdminWindow ad)
	{
		this.ad=ad;
		createInternalFrame();
	}
	private void createInternalFrame()
	{
	  salesAndTransactionWindow = gc.getInternalFrame("Sales and transaction",ad.desktopPane.getWidth(),iFrameHeight);
	  salesAndTransactionWindow.setVisible(true);
	  ad.desktopPane.add(salesAndTransactionWindow);
	}
}
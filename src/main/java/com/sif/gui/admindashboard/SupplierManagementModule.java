package sif.gui;

import swingitems.*;
import sif.gui.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import sif.model.*;

public class SupplierManagementModule 
{
	AdminWindow ad ;
	
	GetContainers gc = new GetContainers();
	
	JInternalFrame supplierManagementWindow;
	int iFrameWidth = 1400;
	int iFrameHeight = 900;
	
	public SupplierManagementModule(AdminWindow ad)
	{
		this.ad=ad;
		createInternalFrame();
	}
	private void createInternalFrame()
	{
	  supplierManagementWindow = gc.getInternalFrame("Supplier management",ad.desktopPane.getWidth(),iFrameHeight);
	  supplierManagementWindow.setVisible(true);
	  ad.desktopPane.add(supplierManagementWindow);
	}
}
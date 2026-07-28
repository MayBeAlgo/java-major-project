package sif.gui;

import swingitems.*;
import sif.gui.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import sif.model.*;
import sif.util.*;
import sif.records.*;

public class InventoryModule  implements ActionListener
{
	AdminWindow ad ;
	GetContainers gc = new GetContainers();
	GetComponents gp = new GetComponents();
	
	JInternalFrame inventoryOptionsWindow;
	
	int iFrameWidth = 1400;
	int iFrameHeight = 900;
	final int smallGap = 32;
	final int bigGap = 64;
	final int COMP_WDTH = 150;
	final int COMP_HGHT = 32;
	
	//option items
    JLabel inventoryOptionLbl; 
	JPanel selectedOptionPanel;
	JButton editProductsBtn,searchProductsBtn,updateStockBtn,lowStockAlertBtn;
	
	ProductsRecord productRec = new ProductsRecord();
	
	public InventoryModule(AdminWindow ad)
	{
		this.ad=ad;
		createInternalFrame();
		controlOperations();
	}
	
	private void createInternalFrame()
	{
	  inventoryOptionsWindow = gc.getInternalFrame("Inventory",ad.desktopPane.getWidth(),iFrameHeight);
	  inventoryOptionsWindow.setVisible(true);
	  
	  selectedOptionPanel = gc.getPanel(Color.gray);
	  selectedOptionPanel.setBounds(inventoryOptionsWindow.getX()+bigGap*3,inventoryOptionsWindow.getY(),inventoryOptionsWindow.getWidth()-inventoryOptionsWindow.getX()+bigGap*3,inventoryOptionsWindow.getHeight());
	  
	  inventoryOptionsWindow.add(selectedOptionPanel);
	  ad.desktopPane.add(inventoryOptionsWindow);
	  
	  addOptions();
	}
	public void showOnFront()
	{
	 try
	  {
	  inventoryOptionsWindow.setSelected(true);   //focus
	  }
	  catch(Exception e)
	  {
		  e.printStackTrace();
	  }
	  inventoryOptionsWindow.toFront();
	}
	
	private void addOptions()
	{
		editProductsBtn = gp.createButton("Edit products",Color.darkGray,16);
		editProductsBtn.setForeground(Color.white);
		
		searchProductsBtn = gp.createButton("Search products",Color.darkGray,16);
		searchProductsBtn.setForeground(Color.white);
		
		updateStockBtn = gp.createButton("Update stock",Color.darkGray,16);
		updateStockBtn.setForeground(Color.white);
		updateStockBtn.setEnabled(false);
		
	    lowStockAlertBtn = gp.createButton("Low stock alert",Color.green,16);
		lowStockAlertBtn.setForeground(Color.black);
		
		
		//set positions
		editProductsBtn.setBounds(inventoryOptionsWindow.getX()+smallGap,inventoryOptionsWindow.getY()+smallGap,COMP_WDTH,COMP_HGHT);
		searchProductsBtn.setBounds(editProductsBtn.getX(),editProductsBtn.getY()+smallGap,COMP_WDTH,COMP_HGHT);
		updateStockBtn.setBounds(searchProductsBtn.getX(),searchProductsBtn.getY()+smallGap,COMP_WDTH,COMP_HGHT);
		lowStockAlertBtn.setBounds(updateStockBtn.getX(),updateStockBtn.getY()+smallGap,COMP_WDTH,COMP_HGHT);
		
		//adding them to internal frame
	    inventoryOptionsWindow.add(editProductsBtn);
		inventoryOptionsWindow.add(searchProductsBtn);
		inventoryOptionsWindow.add(updateStockBtn);
		inventoryOptionsWindow.add(lowStockAlertBtn);
		
	}

	
	//event handling
	private void controlOperations()
	{
	    editProductsBtn.addActionListener(this);
		searchProductsBtn.addActionListener(this);
		updateStockBtn.addActionListener(this);
		lowStockAlertBtn.addActionListener(this);
		System.out.println("action listenr added");
        
	}
	private void clearSelectedOptionPanel()
	{
		selectedOptionPanel.removeAll();
	}
	
	
	//actionlistener
	public void actionPerformed(ActionEvent e)
	{
		String buttonMssg = e.getActionCommand();
		System.out.println(buttonMssg);
		
		if(buttonMssg.equals("Edit products"))
		{
			clearSelectedOptionPanel();
			editProductsResponse();
		}
		else if(buttonMssg.equals("Search products"))
		{
			clearSelectedOptionPanel();
			searchProductsResponse();
		}
		else if(buttonMssg.equals("Update stock"))
		{
			clearSelectedOptionPanel();
			updateStockResponse();
		}
		else if(buttonMssg.equals("Low stock alerts"))
		{
			clearSelectedOptionPanel();
			lowStockAlertResponse();
		}
	}
	
	//response to actions 
	private void editProductsResponse()
	{
		productRec.addFormToPanel(selectedOptionPanel);
		inventoryOptionsWindow.repaint();
		inventoryOptionsWindow.revalidate();
	}
	
	private void searchProductsResponse()
	{
		
	}
	
	private void updateStockResponse()
	{
		
	}
	
	private void lowStockAlertResponse()
	{
		
	}
	
	public JInternalFrame getInternalFrame()
	{
		return inventoryOptionsWindow;
	}
}
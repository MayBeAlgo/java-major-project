package sif.gui;

import swingitems.*;
import sif.gui.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import sif.model.*;
import sif.services.*;

public class GeneralModule implements ActionListener
{
	AdminWindow ad ;
	InventoryService inventoryService = new InventoryService();
	SalesService salesService = new SalesService();
	TableService tableService = new TableService();
	
	
	GetContainers gc = new GetContainers();
	GetComponents gp = new GetComponents();
	
	private JInternalFrame generalOptionWindow;
	private JScrollPane scrollPane;
	private JTable responseTable;
	
	final int iFrameWidth = 1400;
    final int iFrameHeight = 900;
	final int smallGap = 32;
	final int bigGap = 64;
	final int COMP_WDTH = 150;
	final int COMP_HGHT = 32;
    final int table_width = 800;
	final int table_height = 500;
	
	//option items
	JButton totalPurchasesBtn,totalSalesBtn,totalProductsBtn,currRevenueBtn;
	JPanel selectedOptionPanel;
	
	
	//basic structure
	public GeneralModule(AdminWindow ad)
	{
		this.ad=ad;
		createInternalFrame();
		controlOperations();
	}
	private void createInternalFrame()
	{
	  generalOptionWindow = gc.getInternalFrame("General",ad.desktopPane.getWidth(),iFrameHeight);
	  generalOptionWindow.setVisible(true);
	  generalOptionWindow.setLayout(null);
	  
	  selectedOptionPanel = gc.getPanel(Color.gray);
	  selectedOptionPanel.setBounds(generalOptionWindow.getX()+bigGap*3,generalOptionWindow.getY(),generalOptionWindow.getWidth()-generalOptionWindow.getX()+bigGap*2,generalOptionWindow.getHeight());
	  
	  generalOptionWindow.add(selectedOptionPanel);
	  ad.desktopPane.add(generalOptionWindow);
	  ad.desktopPane.setLayout(null);
	  
	  
	  addOptions();
	}
	public void showOnFront()
	{
	  try
	  {
	  generalOptionWindow.setSelected(true);   //focus
	  }
	  catch(Exception e)
	  {
		  e.printStackTrace();
	  }
	  generalOptionWindow.toFront();
	}
	private void addOptions()
	{
		totalPurchasesBtn = gp.createButton("Total purchases",Color.darkGray,16);
		totalPurchasesBtn.setForeground(Color.white);
		
		totalSalesBtn = gp.createButton("Total sales",Color.darkGray,16);
		totalSalesBtn.setForeground(Color.white);
		
		totalProductsBtn = gp.createButton("Total products",Color.darkGray,16);
		totalProductsBtn.setForeground(Color.white);
		
		currRevenueBtn = gp.createButton("Revenue",Color.darkGray,16);
		currRevenueBtn.setForeground(Color.white);
		
		
		//set positions
		totalPurchasesBtn.setBounds(generalOptionWindow.getX()+smallGap,generalOptionWindow.getY()+smallGap,COMP_WDTH,COMP_HGHT);
		totalProductsBtn.setBounds(totalPurchasesBtn.getX(),totalPurchasesBtn.getY()+smallGap,COMP_WDTH,COMP_HGHT);
		totalSalesBtn.setBounds(totalProductsBtn.getX(),totalProductsBtn.getY()+smallGap,COMP_WDTH,COMP_HGHT);
		currRevenueBtn.setBounds(totalSalesBtn.getX(),totalSalesBtn.getY()+smallGap,COMP_WDTH,COMP_HGHT);
		
		//adding them to internal frame
		generalOptionWindow.add(totalPurchasesBtn);
		generalOptionWindow.add(totalProductsBtn);
		generalOptionWindow.add(totalSalesBtn);
		generalOptionWindow.add(currRevenueBtn);
		
	}
	
	
	
	//response generation
	private void totalPurchasesResponse()
	{
        responseTable = inventoryService.totalPurchases();
		tableService.enableSorting(responseTable);
		addScrollPane();
	}
	private void totalProductsResponse()
	{
		responseTable = inventoryService.totalProducts();
		tableService.enableSorting(responseTable);
		addScrollPane();
	}
	private void totalSalesResponse()
	{
		responseTable = salesService.totalSales();
		tableService.enableSorting(responseTable);
		addScrollPane();
		System.out.println("sales added to panel");
	}
	private void addScrollPane()
	{
		scrollPane = new JScrollPane(responseTable);
		scrollPane.setVisible(true);
		scrollPane.setBounds(bigGap*2,bigGap,table_width,table_height);
		selectedOptionPanel.add(scrollPane);
		System.out.println(scrollPane.isVisible());
	}
	
	

	//event handling
	private void controlOperations()
	{
		totalPurchasesBtn.addActionListener(this);
		totalSalesBtn.addActionListener(this);
		totalProductsBtn.addActionListener(this);
		currRevenueBtn.addActionListener(this);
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
		if(buttonMssg.equals("Total purchases"))
		{
			clearSelectedOptionPanel();
			totalPurchasesResponse();
		}
		if(buttonMssg.equals("Total products"))
		{
			clearSelectedOptionPanel();
			totalProductsResponse();
		}
		if(buttonMssg.equals("Total sales"))
		{
			clearSelectedOptionPanel();
			totalSalesResponse();
		}
	}
	
	//get internal frame object instance 
	public JInternalFrame getInternalFrame()
	{
		return generalOptionWindow;
	}
}
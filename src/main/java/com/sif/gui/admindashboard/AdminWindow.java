package sif.gui;

import swingitems.GetContainers;
import swingitems.GetComponents;
import sif.gui.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import sif.services.*;
import sif.model.*;

public class AdminWindow extends UserWindowTemplate implements ActionListener
{
	GetComponents gp = new GetComponents();
	GetContainers gc = new GetContainers();
	
	//option panel references 
	private GeneralModule generalModule;
	private InventoryModule inventoryModule;
	private UserManagementModule userManagementModule;
	private PurchasesModule purchasesModule;
	
	
	//adminwindow elements
	JFrame adminDashBoard;
	JLabel adminDashboardLbl;
	JPanel adminFeaturesPanel,adminControlPanel,windowBannerPanel;
	JLabel adminProfileIcon;
	
	//options
	JButton generalBtn,userManagementBtn,inventoryBtn,productsBtn,salesBtn,supplierManagementBtn,logOutBtn,refreshBtn;

    //desktop pane for control panel
	JDesktopPane desktopPane = new JDesktopPane();
	
	//constants
	final int verticalGap = 50;
	final int horizontalGap = 50;
	final int COMP_WDTH = 200;
	final int COMP_HGHT = 32;
	final int IMG_WDTH = 100;
	final int IMG_HGHT = 100;
	String profileIconPath = "/images/profileImage.png";
	
	public AdminWindow()
	{
		//creates a window using UserWindowTemplate with given string
		super("Admin Dashboard");
		createAdminFrame();
	}
	private void createAdminFrame()
	{	
		//inherited elements
		adminDashBoard = userDashBoard;
		adminFeaturesPanel = featuresPanel;
		adminControlPanel = controlPanel;
		windowBannerPanel = windowBanner;
		
		adminDashBoard.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		//adding them to panel
		adminDashBoard.add(adminFeaturesPanel);
		adminDashBoard.add(adminControlPanel);
		adminDashBoard.add(windowBannerPanel);
		addComponents();
	    addListeners();
	    adminDashBoard.setVisible(true);
	}
	private void addComponents()
	{
		addBannerComponents();
		addFeaturePanelComponents();
		addControlPanelComponents();
	}
	private void addFeaturePanelComponents()
	{
		adminProfileIcon = gp.getLabelWithImage(profileIconPath);
		adminProfileIcon.setBounds(adminFeaturesPanel.getX()+horizontalGap*2,adminFeaturesPanel.getY()+20,IMG_WDTH,IMG_HGHT);
		
		//features
		generalBtn = gp.createButton("General",Color.lightGray,16);
		userManagementBtn = gp.createButton("User management",Color.gray,16);
		inventoryBtn = gp.createButton("Inventory",Color.lightGray,16);
		productsBtn = gp.createButton("Purchases",Color.gray,16);
		salesBtn = gp.createButton("Sales and transactions",Color.lightGray,16);
		supplierManagementBtn = gp.createButton("Supplier management",Color.gray,16);
		logOutBtn = gp.createButton("Log out",Color.red,16);
		refreshBtn = gp.createButton("Refresh",Color.cyan,16);
		logOutBtn.setForeground(Color.white);
		
		//setting bounds
		generalBtn.setBounds(adminFeaturesPanel.getX()+horizontalGap,adminProfileIcon.getHeight()+verticalGap*2,COMP_WDTH,COMP_HGHT);
		userManagementBtn.setBounds(generalBtn.getX(),generalBtn.getY()+generalBtn.getHeight()+20,COMP_WDTH,COMP_HGHT);
		inventoryBtn.setBounds(generalBtn.getX(),userManagementBtn.getY()+userManagementBtn.getHeight()+20,COMP_WDTH,COMP_HGHT);
		productsBtn.setBounds(generalBtn.getX(),inventoryBtn.getY()+inventoryBtn.getHeight()+20,COMP_WDTH,COMP_HGHT);
		salesBtn.setBounds(generalBtn.getX(),productsBtn.getY()+productsBtn.getHeight()+20,COMP_WDTH,COMP_HGHT);
		supplierManagementBtn.setBounds(generalBtn.getX(),salesBtn.getY()+salesBtn.getHeight()+20,COMP_WDTH,COMP_HGHT);
		logOutBtn.setBounds(generalBtn.getX(),supplierManagementBtn.getY()+verticalGap*2,COMP_WDTH,COMP_HGHT);
		refreshBtn.setBounds(logOutBtn.getX(),logOutBtn.getY()+verticalGap,COMP_WDTH,COMP_HGHT);
		
		
		
		adminFeaturesPanel.add(generalBtn);
	    adminFeaturesPanel.add(userManagementBtn);
		adminFeaturesPanel.add(inventoryBtn);
		adminFeaturesPanel.add(productsBtn);
		adminFeaturesPanel.add(salesBtn);
		adminFeaturesPanel.add(supplierManagementBtn);
		adminFeaturesPanel.add(logOutBtn);
		adminFeaturesPanel.add(refreshBtn);
		
		
		adminFeaturesPanel.add(adminProfileIcon);
		
	}
	
	private void addControlPanelComponents()
	{
	  desktopPane.setSize(adminControlPanel.getWidth(),adminControlPanel.getHeight());
	  //System.out.println("control width:"+adminControlPanel.getWidth()+" control height:"+adminControlPanel.getHeight());
	  adminControlPanel.add(desktopPane);
	}
	private void addBannerComponents()
	{ 
		adminDashboardLbl = gp.createLabel("ADMIN DASHBOARD",40);
		adminDashboardLbl.setBounds(windowBannerPanel.getWidth()/3,windowBannerPanel.getY()+25,COMP_WDTH*3,COMP_HGHT*2);
		adminDashboardLbl.setForeground(Color.black);
		
		windowBannerPanel.add(adminDashboardLbl);
	}
	//@override
	public void actionPerformed(ActionEvent e)
    {
		String selectedOption = e.getActionCommand();
		System.out.println(selectedOption);
		if(selectedOption.equals("General"))
		{
		     if(generalModule ==null|| generalModule.getInternalFrame().isClosed())
			 {
				 generalModule = new GeneralModule(this);
				 generalModule.showOnFront();
			 }
			 else
			 {
				 generalModule.showOnFront();
			 }
		}
		else if(selectedOption.equals("User management"))
		{
			 if(userManagementModule ==null|| userManagementModule.getInternalFrame().isClosed())
			 {
				 userManagementModule = new UserManagementModule(this);
				 userManagementModule.showOnFront();
			 }
			 else
			 {
				 userManagementModule.showOnFront();
			 }
		}
		else if(selectedOption.equals("Inventory"))
		{
			if(inventoryModule ==null||inventoryModule.getInternalFrame().isClosed())
			 {
				 inventoryModule = new InventoryModule(this);
				  inventoryModule.showOnFront();
			 }
			 else
			 {
				 inventoryModule.showOnFront();
			 }
		}
		else if(selectedOption.equals("Purchases"))
		{	
			if(purchasesModule ==null||purchasesModule.getInternalFrame().isClosed())
			 {
				 purchasesModule = new PurchasesModule(this);
				  purchasesModule.showOnFront();
			 }
			 else
			 {
				 purchasesModule.showOnFront();
			 }
		}
		else if(selectedOption.equals("Sales and transactions"))
		{
			//removeOtherFrames();
			new SalesAndTransactionModule(this);
		}
		else if(selectedOption.equals("Supplier management"))
		{
			//removeOtherFrames();
			new SupplierManagementModule(this);
		}
		else if(selectedOption.equals("Refresh"))
		{
			adminDashBoard.repaint();
			adminDashBoard.revalidate();
		}
		else if(selectedOption.equals("Log out"))
		{
			
			if(JOptionPane.showConfirmDialog(null,"Are you sure? do you want to log out?")==JOptionPane.YES_OPTION)
			{
			adminDashBoard.dispose();
			}
		}
	}

	
	private void addListeners()
	{
		generalBtn.addActionListener(this);
		userManagementBtn.addActionListener(this);
		inventoryBtn.addActionListener(this);
		productsBtn.addActionListener(this);
		salesBtn.addActionListener(this);
		supplierManagementBtn.addActionListener(this);
		logOutBtn.addActionListener(this);
		refreshBtn.addActionListener(this);
		
	}
}
package sif.records;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import swingitems.*;
import java.sql.*;
import java.util.*;
import sif.util.*;


public class Suppliers implements ActionListener
{
	GetComponents gp = new GetComponents();
	GetContainers gc = new GetContainers();
	SaveEventData sed = new SaveEventData();
	
	JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15,l16;
	JTextField tf1,tf2,tf3,tf4,tf5,tf6,tf7,tf8,tf9,tf10,tf11,tf12,tf13,tf14,tf15,tf16,tfSearch;
	
	JButton bSave,bClear,bExit,bUpdate,bSearch;
    JComboBox<String> l11_cmbox ;
    String[] yn = {"YES","NO"};
	JPanel supplierPanel;
	
	//constants
	final int gap=40;
	final int labelSize = 13;
	final int btnSize = 13;
	final int COMP_WDTH = 200;
	final int COMP_HGHT = 28;
	final String tableName = "a stock items";
	
	ArrayList<JLabel> labels;
	ArrayList<JComponent> dataFields;

	public JPanel getSupplierPanel()
	{
		return supplierPanel;
		
	}
	public Suppliers()
	{
		formWindow();
		addComponents();
		controlOperations();
	}
	
	//To create the basic structure of the form
	public void formWindow()
	{
	    supplierPanel = gc.getPanel(Color.gray);
	}
	
	//TO create the essential components
	public void addComponents()
	{

		//pass component object along with its name
		l1 = gp.createLabel("Supplier ID",labelSize); 
		l2 = gp.createLabel("Supplier Number",labelSize);
		l3 = gp.createLabel("Supplier Name",labelSize);
		l4 = gp.createLabel("Address",labelSize);
		l5 = gp.createLabel("City",labelSize);
		l6 = gp.createLabel("Country",labelSize);
		l7 = gp.createLabel("Contact Person",labelSize);
		l8 = gp.createLabel("Phone Number",labelSize);
		l9 = gp.createLabel("Email",labelSize);
		l10 = gp.createLabel("Balance",labelSize);
		l11 = gp.createLabel("Is Stock Available",labelSize);
		l12 = gp.createLabel("Date Added",labelSize);
		l13 = gp.createLabel("Added By",labelSize);
		l14 = gp.createLabel("Date Updated",labelSize);
		l15 = gp.createLabel("Updated By",labelSize);
		
		
	
		//textfields for the labels
		tf1 = gp.createTextField("");
		tf2 = gp.createTextField("");
		tf3 = gp.createTextField("");
		tf4 = gp.createTextField("");
		tf5 = gp.createTextField("");
		tf6 = gp.createTextField("");
		tf7 = gp.createTextField("");
		tf8 = gp.createTextField("");
		tf9 = gp.createTextField("");
		tf10 = gp.createTextField("");
		tf11 = gp.createTextField("");
		tf12 = gp.createTextField("");
		tf13 = gp.createTextField("");
		tf14 = gp.createTextField("");
		tf15 = gp.createTextField("");
		
		//adding save,clear,exit buttons
		bSave = gp.createButton("SAVE",Color.lightGray,btnSize);
		bClear = gp.createButton("CLEAR",Color.lightGray,btnSize);
		bExit = gp.createButton("EXIT",Color.lightGray,btnSize);
		bSearch = gp.createButton("SEARCH",Color.lightGray,btnSize);
		bUpdate = gp.createButton("UPDATE",Color.lightGray,btnSize);
		
		//set bounds of the components [changes on first label and textfield reflect on other components too as they are aligned wrt first label] 
		l1.setBounds(COMP_WDTH-100,COMP_HGHT,COMP_WDTH,COMP_HGHT);supplierPanel.add(l1);
		tf1.setBounds(l1.getX()+gap*3,l1.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tf1);
		
		
	    l2.setBounds(l1.getX(),l1.getY()+gap,COMP_WDTH,COMP_HGHT);supplierPanel.add(l2);
	    tf2.setBounds(tf1.getX(),l2.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tf2);
		l3.setBounds(l2.getX(),l2.getY()+gap,COMP_WDTH,COMP_HGHT);supplierPanel.add(l3);
		tf3.setBounds(tf2.getX(),l3.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tf3);
		l4.setBounds(l3.getX(),l3.getY()+gap,COMP_WDTH,COMP_HGHT);supplierPanel.add(l4);
		tf4.setBounds(tf3.getX(),l4.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tf4);
	   	l5.setBounds(l4.getX(),l4.getY()+gap,COMP_WDTH,COMP_HGHT);supplierPanel.add(l5);
		tf5.setBounds(tf4.getX(),l5.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tf5);
       	l6.setBounds(l5.getX(),l5.getY()+gap,COMP_WDTH,COMP_HGHT);supplierPanel.add(l6);
		tf6.setBounds(tf5.getX(),l6.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tf6);
		l7.setBounds(l6.getX(),l6.getY()+gap,COMP_WDTH,COMP_HGHT);supplierPanel.add(l7);
		tf7.setBounds(tf6.getX(),l7.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tf7);
		l8.setBounds(l7.getX(),l7.getY()+gap,COMP_WDTH,COMP_HGHT);supplierPanel.add(l8);
		tf8.setBounds(tf6.getX(),l8.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tf8);
		l9.setBounds(l8.getX(),l8.getY()+gap,COMP_WDTH,COMP_HGHT);supplierPanel.add(l9);
		tf9.setBounds(tf6.getX(),l9.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tf9);
		l10.setBounds(l9.getX(),l9.getY()+gap,COMP_WDTH,COMP_HGHT);supplierPanel.add(l10);
		tf10.setBounds(tf6.getX(),l10.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tf10);
		l11.setBounds(l10.getX(),l10.getY()+gap,COMP_WDTH,COMP_HGHT);supplierPanel.add(l11);
		tf11.setBounds(tf6.getX(),l11.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tf11);
		l12.setBounds(l11.getX(),l11.getY()+gap,COMP_WDTH,COMP_HGHT);supplierPanel.add(l12);
		tf12.setBounds(tf11.getX(),l12.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tf12);
		l13.setBounds(l12.getX(),l12.getY()+gap,COMP_WDTH,COMP_HGHT);supplierPanel.add(l13);
		tf13.setBounds(tf12.getX(),l13.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tf13);
		l14.setBounds(l13.getX(),l13.getY()+gap,COMP_WDTH,COMP_HGHT);supplierPanel.add(l14);
		tf14.setBounds(tf13.getX(),l14.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tf14);
		l15.setBounds(l14.getX(),l14.getY()+gap,COMP_WDTH,COMP_HGHT);supplierPanel.add(l15);
		tf15.setBounds(tf14.getX(),l15.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tf15);

		
		//buttons at the bottom of the window
		bSearch.setBounds(tfSearch.getX(),tfSearch.getY()+gap,COMP_WDTH-100,COMP_HGHT);supplierPanel.add(bSearch);
		tfSearch.setBounds(tf1.getWidth()+tf1.getY()+gap*5,tf1.getY(),COMP_WDTH,COMP_HGHT);supplierPanel.add(tfSearch);
		
		//buttons at the bottom of the window
		bSave.setBounds(tf8.getWidth()+tf8.getY()+gap*2,tf8.getY()+gap,COMP_WDTH-100,COMP_HGHT);supplierPanel.add(bSave);
		bClear.setBounds(bSave.getX(),bSave.getY()+gap,COMP_WDTH-100,COMP_HGHT);supplierPanel.add(bClear);
		bExit.setBounds(bClear.getX(),bClear.getY()+gap,COMP_WDTH-100,COMP_HGHT);supplierPanel.add(bExit);
		bUpdate.setBounds(bExit.getX(),bExit.getY()+gap,COMP_WDTH-100,COMP_HGHT);supplierPanel.add(bUpdate);
			
		bSave.setFocusable(false);
		bClear.setFocusable(false);
		bExit.setFocusable(false);
		
		tf1.setEditable(false);
	    bUpdate.setEnabled(false);	
	}
	private void setComponentStatus()
	{
		labels = new ArrayList<>(Arrays.asList(l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15));
		dataFields =new ArrayList<>(Arrays.asList(tf1,tf2,tf3,tf4,tf5,tf6,tf7,tf8,tf9,tf10,tf11,tf12,tf13,tf14,tf15));
	}

	public void actionPerformed(ActionEvent e)
	{
        String buttonMssg = e.getActionCommand();
		setComponentStatus();
	    sed.sendCurrentData(labels,dataFields,tableName);	
		
		if(e.getActionCommand().equals("SAVE"))
		{		
	        sed.processEnteredData(buttonMssg);
		}
			
	    else if(e.getActionCommand().equals("SEARCH"))
		{
			bSave.setEnabled(false);
			bUpdate.setEnabled(true);
				
			sed.saveSearchInfo(tfSearch,l1.getText());
            sed.processEnteredData(buttonMssg);
		}
		else if(e.getActionCommand().equals("UPDATE"))
		{
			sed.processEnteredData(buttonMssg);	
		}
		else if(e.getActionCommand().equals("CLEAR"))
           {
			   bSave.setEnabled(true);
			   bUpdate.setEnabled(false);
			   
			    tf1.setText("");
				tf2.setText("");
				tf3.setText("");
				tf4.setText("");
				tf5.setText("");
				tf6.setText("");
				tf7.setText("");
				tf8.setText("");
				tf9.setText("");
				tf10.setText("");
				tf11.setText("");
				tf12.setText("");
				tf13.setText("");
				tf14.setText("");
				tf15.setText("");
				tfSearch.setText("");
		   }	
	}
		
		public void controlOperations()
		{
			bSave.addActionListener(this);
			bSearch.addActionListener(this);
			bUpdate.addActionListener(this);
			bClear.addActionListener(this);
			bExit.addActionListener(this);
			
		}
}
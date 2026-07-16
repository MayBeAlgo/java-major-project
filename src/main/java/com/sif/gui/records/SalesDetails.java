package sif.records;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import swingitems.*;
import java.sql.*;
import java.util.*;
import sif.util.*;

public class SalesDetails extends JFrame implements ActionListener
{
	
	GetComponents gp = new GetComponents();
	GetContainers gc = new GetContainers();
	SaveEventData sed = new SaveEventData();
	
	JLabel l1,l2,l3,l4,l5,l6,l7,l8;
	JTextField tf1,tf2,tf3,tf4,tf5,tf6,tf7,tf8,tfSearch;
	JPanel salesDetailsPanel;
	JButton bSave,bClear,bExit,bSearch,bUpdate;
	
	//constants
	final int gap=40;
	final int labelSize = 13;
	final int btnSize = 13;
	final int COMP_WDTH = 200;
	final int COMP_HGHT = 28;
	final String tableName = "a_sales_details";
	
	ArrayList<JLabel> labels;
	ArrayList<JComponent> dataFields;

	public JPanel getSalesDetailsPanel()
	{
		return salesDetailsPanel;
		
	}
	public SalesDetails()
	{
		formWindow();
		addComponents();
		controlOperations();
	}
	
	//To create the basic structure of the form
	public void formWindow()
	{
	   salesDetailsPanel = gc.getPanel(Color.gray);
	}
	
	//TO create the essential components
	public void addComponents()
	{
		//pass component object along with its name
		l1 = gp.createLabel("Sales ID ",labelSize); 
		l2 = gp.createLabel("Sales Number ",labelSize);
		l3 = gp.createLabel("Supplier Number ",labelSize);
		l4 = gp.createLabel("Product id",labelSize);
		l5 = gp.createLabel("Sales Quantity ",labelSize);
		l6 = gp.createLabel("Purchasing Price ",labelSize);
		l7 = gp.createLabel("Sales Price ",labelSize);
		l8 = gp.createLabel("Sales Total Amount ",labelSize);
	
		//textfields for the labels
		tf1 = gp.createTextField("");
		tf2 = gp.createTextField("");
		tf3 = gp.createTextField("");
		tf4 = gp.createTextField("");
		tf5 = gp.createTextField("");
		tf6 = gp.createTextField("");
		tf7 = gp.createTextField("");
		tf8 = gp.createTextField("");
	
		//adding save,clear,exit buttons
		bSave = gp.createButton("SAVE",Color.lightGray,btnSize);
		bClear = gp.createButton("CLEAR",Color.lightGray,btnSize);
		bExit = gp.createButton("EXIT",Color.lightGray,btnSize);
		bSearch = gp.createButton("SEARCH",Color.lightGray,btnSize);
		bUpdate = gp.createButton("UPDATE",Color.lightGray,btnSize);
		
		
		//set bounds of the components [changes on first label and textfield reflect on other components too as they are aligned wrt first label] 
		l1.setBounds(COMP_WDTH-100,COMP_HGHT,COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(l1);
		tf1.setBounds(l1.getX()+gap*3,l1.getY(),COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(tf1);
		
	    l2.setBounds(l1.getX(),l1.getY()+gap,COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(l2);
	    tf2.setBounds(tf1.getX(),l2.getY(),COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(tf2);
		l3.setBounds(l2.getX(),l2.getY()+gap,COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(l3);
		tf3.setBounds(tf2.getX(),l3.getY(),COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(tf3);
		l4.setBounds(l3.getX(),l3.getY()+gap,COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(l4);
		tf4.setBounds(tf3.getX(),l4.getY(),COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(tf4);
	   	l5.setBounds(l4.getX(),l4.getY()+gap,COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(l5);
		tf5.setBounds(tf4.getX(),l5.getY(),COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(tf5);
       	l6.setBounds(l5.getX(),l5.getY()+gap,COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(l6);
		tf6.setBounds(tf5.getX(),l6.getY(),COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(tf6);
		l7.setBounds(l6.getX(),l6.getY()+gap,COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(l7);
		tf7.setBounds(tf6.getX(),l7.getY(),COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(tf7);
		l8.setBounds(l7.getX(),l7.getY()+gap,COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(l8);
		tf8.setBounds(tf6.getX(),l8.getY(),COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(tf8);
		
		//buttons at the bottom of the window
		bSearch.setBounds(tfSearch.getX(),tfSearch.getY()+gap,COMP_WDTH-100,COMP_HGHT);salesDetailsPanel.add(bSearch);
		tfSearch.setBounds(tf1.getWidth()+tf1.getY()+gap*5,tf1.getY(),COMP_WDTH,COMP_HGHT);salesDetailsPanel.add(tfSearch);
		
		
		bSave.setBounds(tf8.getWidth()+tf8.getY()+gap*2,tf8.getY()+gap,COMP_WDTH-100,COMP_HGHT);salesDetailsPanel.add(bSave);
		bClear.setBounds(bSave.getX(),bSave.getY()+gap,COMP_WDTH-100,COMP_HGHT);salesDetailsPanel.add(bClear);
		bExit.setBounds(bClear.getX(),bClear.getY()+gap,COMP_WDTH-100,COMP_HGHT);salesDetailsPanel.add(bExit);
		bUpdate.setBounds(bExit.getX(),bExit.getY()+gap,COMP_WDTH-100,COMP_HGHT);salesDetailsPanel.add(bUpdate);
			
       		
       	bSave.setFocusable(false);
		bClear.setFocusable(false);
		bExit.setFocusable(false);
		
		tf1.setEditable(false);
	    bUpdate.setEnabled(false);	
	}
	private void setComponentStatus()
	{
		labels = new ArrayList<>(Arrays.asList(l1,l2,l3,l4,l5,l6,l7,l8));
		dataFields =new ArrayList<>(Arrays.asList(tf1,tf2,tf3,tf4,tf5,tf6,tf7,tf8));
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
			try
			{
				tf1.setText("");
				tf2.setText("");
				tf3.setText("");
				tf4.setText("");
				tf5.setText("");
				tf6.setText("");
				tf7.setText("");
				tf8.setText("");
				tfSearch.setText("");
					
			}
			catch(Exception e4)
			{
				System.out.println(e4);
			}
		}
			
		else if(e.getActionCommand().equals("EXIT"))
			{
				System.out.println("Exited");
			}
	}
	private void controlOperations()
	{
		bSave.addActionListener(this);
		bClear.addActionListener(this);
		bUpdate.addActionListener(this);
		bSearch.addActionListener(this);
		bExit.addActionListener(this);
		
	}
		
}

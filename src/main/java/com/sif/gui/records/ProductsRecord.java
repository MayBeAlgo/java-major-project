package sif.records;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import swingitems.*;
import java.sql.*;
import java.util.*;
import sif.util.*;

public class ProductsRecord extends JFrame implements ActionListener
{
	
	GetComponents gp = new GetComponents();
	GetContainers gc = new GetContainers();
	SaveEventData sed = new SaveEventData();
	
	JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,idLabel;
	JTextField tf1,tf2,tf3,tf4,tf5,tf6,tf7,tf8,tf9,tf10,tf11,idField,tfSearch;
	JPanel productsRecordPanel;
	JButton bSave,bClear,bExit,bSearch,bUpdate;
	
	//constants
	final int gap=40;
	final int labelSize = 13;
	final int btnSize = 13;
	final int COMP_WDTH = 200;
	final int COMP_HGHT = 28;
	final String tableName = "a_products";
	
	ArrayList<JLabel> labels;
	ArrayList<JComponent> dataFields;

	public JPanel getProductsRecordPanel()
	{
		return productsRecordPanel;
		
	}
	public ProductsRecord()
	{
		formWindow();
	}
	
	//To create the basic structure of the form
	public void formWindow()
	{
	   //pass component object along with its name
	   idLabel = gp.createLabel("Product id",labelSize);
		l1 = gp.createLabel("Product name",labelSize); 
		l2 = gp.createLabel("Category",labelSize);
		l3 = gp.createLabel("Purchase price",labelSize);
		l4 = gp.createLabel("Selling price",labelSize);
		l5 = gp.createLabel("Stock quantity",labelSize);
		l6 = gp.createLabel("Supplier id",labelSize);
		l7 = gp.createLabel("Description",labelSize);
		l8 = gp.createLabel("Date added",labelSize);
		l9 = gp.createLabel("Added by",labelSize);
		l10 = gp.createLabel("Date updated",labelSize);
		l11 = gp.createLabel("Updated by",labelSize);
		
	
		//textfields for the labels
		idField = gp.createTextField("");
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
		tfSearch = gp.createTextField("");
		
	
		//adding save,clear,exit buttons
		bSave = gp.createButton("SAVE",Color.lightGray,btnSize);
		bClear = gp.createButton("CLEAR",Color.lightGray,btnSize);
		bSearch = gp.createButton("SEARCH",Color.lightGray,btnSize);
		bUpdate = gp.createButton("UPDATE",Color.lightGray,btnSize);
		
	}
	
	//TO create the essential components
	public void addFormToPanel(JPanel productsRecordPanel)
	{
		
		this.productsRecordPanel = productsRecordPanel;
		
		//set bounds of the components [changes on first label and textfield reflect on other components too as they are aligned wrt first label] 
		idLabel.setBounds(COMP_WDTH-100,COMP_HGHT,COMP_WDTH,COMP_HGHT);productsRecordPanel.add(idLabel);
		idField.setBounds(idLabel.getX()+gap*3,idLabel.getY(),COMP_WDTH,COMP_HGHT);productsRecordPanel.add(idField);
		
		l1.setBounds(idLabel.getX(),idLabel.getY()+gap,COMP_WDTH,COMP_HGHT);productsRecordPanel.add(l1);
	    tf1.setBounds(idField.getX(),l1.getY(),COMP_WDTH,COMP_HGHT);productsRecordPanel.add(tf1);
	    l2.setBounds(l1.getX(),l1.getY()+gap,COMP_WDTH,COMP_HGHT);productsRecordPanel.add(l2);
	    tf2.setBounds(tf1.getX(),l2.getY(),COMP_WDTH,COMP_HGHT);productsRecordPanel.add(tf2);
		l3.setBounds(l2.getX(),l2.getY()+gap,COMP_WDTH,COMP_HGHT);productsRecordPanel.add(l3);
		tf3.setBounds(tf2.getX(),l3.getY(),COMP_WDTH,COMP_HGHT);productsRecordPanel.add(tf3);
		l4.setBounds(l3.getX(),l3.getY()+gap,COMP_WDTH,COMP_HGHT);productsRecordPanel.add(l4);
		tf4.setBounds(tf3.getX(),l4.getY(),COMP_WDTH,COMP_HGHT);productsRecordPanel.add(tf4);
	   	l5.setBounds(l4.getX(),l4.getY()+gap,COMP_WDTH,COMP_HGHT);productsRecordPanel.add(l5);
		tf5.setBounds(tf4.getX(),l5.getY(),COMP_WDTH,COMP_HGHT);productsRecordPanel.add(tf5);
       	l6.setBounds(l5.getX(),l5.getY()+gap,COMP_WDTH,COMP_HGHT);productsRecordPanel.add(l6);
		tf6.setBounds(tf5.getX(),l6.getY(),COMP_WDTH,COMP_HGHT);productsRecordPanel.add(tf6);
		l7.setBounds(l6.getX(),l6.getY()+gap,COMP_WDTH,COMP_HGHT);productsRecordPanel.add(l7);
		tf7.setBounds(tf6.getX(),l7.getY(),COMP_WDTH,COMP_HGHT);productsRecordPanel.add(tf7);
		l8.setBounds(l7.getX(),l7.getY()+gap,COMP_WDTH,COMP_HGHT);productsRecordPanel.add(l8);
		tf8.setBounds(tf7.getX(),l8.getY(),COMP_WDTH,COMP_HGHT);productsRecordPanel.add(tf8);
		l9.setBounds(l8.getX(),l8.getY()+gap,COMP_WDTH,COMP_HGHT);productsRecordPanel.add(l9);
		tf9.setBounds(tf8.getX(),l9.getY(),COMP_WDTH,COMP_HGHT);productsRecordPanel.add(tf9);
		l10.setBounds(l9.getX(),l9.getY()+gap,COMP_WDTH,COMP_HGHT);productsRecordPanel.add(l10);
		tf10.setBounds(tf9.getX(),l10.getY(),COMP_WDTH,COMP_HGHT);productsRecordPanel.add(tf10);
		l11.setBounds(l10.getX(),l10.getY()+gap,COMP_WDTH,COMP_HGHT);productsRecordPanel.add(l11);
		tf11.setBounds(tf10.getX(),l11.getY(),COMP_WDTH,COMP_HGHT);productsRecordPanel.add(tf11);
		tfSearch.setBounds(tf1.getWidth()+tf1.getY()+gap*6,tf1.getY(),COMP_WDTH,COMP_HGHT);productsRecordPanel.add(tfSearch);
		
		//buttons at the bottom of the window
		bSearch.setBounds(tfSearch.getX(),tfSearch.getY()+gap,COMP_WDTH-100,COMP_HGHT);productsRecordPanel.add(bSearch);
		bSave.setBounds(tf7.getWidth()+tf7.getY()+gap*2,tf4.getY()+gap,COMP_WDTH-100,COMP_HGHT);productsRecordPanel.add(bSave);
		bClear.setBounds(bSave.getX(),bSave.getY()+gap,COMP_WDTH-100,COMP_HGHT);productsRecordPanel.add(bClear);
		bUpdate.setBounds(bClear.getX(),bClear.getY()+gap,COMP_WDTH-100,COMP_HGHT);productsRecordPanel.add(bUpdate);
			
       		
       	bSave.setFocusable(false);
		bClear.setFocusable(false);
		
		//idField.setEditable(false);
	    bUpdate.setEnabled(false);	
		
		controlOperations();
	}
	private void setComponentStatus()
	{
		labels = new ArrayList<>(Arrays.asList(idLabel,l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11));
		dataFields =new ArrayList<>(Arrays.asList(idField,tf1,tf2,tf3,tf4,tf5,tf6,tf7,tf8,tf9,tf10,tf11));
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
			idField.setEditable(false);
			
			sed.saveSearchInfo(tfSearch,idLabel.getText());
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
			idField.setEditable(true);
			try
			{
				idField.setText("");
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
				tfSearch.setText("");
					
			}
			catch(Exception e4)
			{
				System.out.println(e4);
			}
		}
	}
	private void controlOperations()
	{
		bSave.addActionListener(this);
		bClear.addActionListener(this);
		bUpdate.addActionListener(this);
		bSearch.addActionListener(this);
	}
		
}
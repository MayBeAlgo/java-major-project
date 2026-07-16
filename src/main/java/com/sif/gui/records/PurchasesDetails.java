package sif.records;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import swingitems.*;
import java.sql.*;
import java.util.*;
import sif.util.*;

public class PurchasesDetails extends JFrame implements ActionListener
{
	GetComponents gp = new GetComponents();
	GetContainers gc = new GetContainers();
	SaveEventData sed = new SaveEventData();
	
	JLabel l1,l2,l3,l4,l5,l6,l7,l8;
	JTextField tf1,tf2,tf3,tf4,tf5,tf6,tf7,tf8,tfSearch;
	JPanel purchaseDetailsPanel;
	JButton bSave,bClear,bExit,bSearch,bUpdate;
	
	//constants
	final int gap=40;
	final int labelSize = 13;
	final int btnSize = 13;
	final int COMP_WDTH = 200;
	final int COMP_HGHT = 28;
	final String tableName = "a_purchases_detail";
	
	ArrayList<JLabel> labels;
	ArrayList<JComponent> dataFields;

	public JPanel getPurchaseDetailsPanel()
	{
		return purchaseDetailsPanel;
	}
	
	public PurchasesDetails()
	{
		formWindow();
		addComponents();
		controlOperations();
	}
	//To create the basic structure of the form
	public void formWindow()
	{
	   purchaseDetailsPanel = gc.getPanel(Color.gray);	   
	  
	}
	//TO create the components
	public void addComponents()
	{
		                                                                          //VIEW
		//pass component object along with its name
		l1 = gp.createLabel("Purchase_ID",labelSize); 
		l2 = gp.createLabel("Purchase_Number",labelSize);
		l3 = gp.createLabel("Supplier_Number",labelSize);
		l4 = gp.createLabel("Stock_Item",labelSize);
		l5 = gp.createLabel("Purchasing_Quantity",labelSize);
		l6 = gp.createLabel("Purchasing_Price",labelSize);
		l7 = gp.createLabel("Selling_Price",labelSize);
		l8 = gp.createLabel("Purchasing_Total_Amount",labelSize);
	
		//textfields for the labels
		tf1 = gp.createTextField("");
		tf2 = gp.createTextField("");
		tf3 = gp.createTextField("");
		tf4 = gp.createTextField("");
		tf5 = gp.createTextField("");
		tf6 = gp.createTextField("");
		tf7 = gp.createTextField("");
		tf8 = gp.createTextField("");
		tfSearch = gp.createTextField("");
	
		
		//adding save,clear,exit buttons
		bSave = gp.createButton("SAVE",Color.green,btnSize);
		bClear = gp.createButton("CLEAR",Color.red,btnSize);
		bExit = gp.createButton("EXIT",Color.cyan,btnSize);
		bSearch = gp.createButton("SEARCH",Color.gray,btnSize);
		bUpdate = gp.createButton("UPDATE",Color.gray,btnSize);
		
		//set bounds of the components 
		tfSearch.setBounds(tf1.getWidth()+tf1.getY()+gap*5,tf1.getY(),COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(tfSearch);
		bSearch.setBounds(tfSearch.getX(),tfSearch.getY()+gap,COMP_WDTH-100,COMP_HGHT);purchaseDetailsPanel.add(bSearch);
		
		l1.setBounds(COMP_WDTH-100,COMP_HGHT,COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(l1);
		tf1.setBounds(l1.getX()+gap*3,l1.getY(),COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(tf1);
	    l2.setBounds(l1.getX(),l1.getY()+gap,COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(l2);
	    tf2.setBounds(tf1.getX(),l2.getY(),COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(tf2);
		l3.setBounds(l2.getX(),l2.getY()+gap,COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(l3);
		tf3.setBounds(tf2.getX(),l3.getY(),COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(tf3);
		l4.setBounds(l3.getX(),l3.getY()+gap,COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(l4);
		tf4.setBounds(tf3.getX(),l4.getY(),COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(tf4);
	   	l5.setBounds(l4.getX(),l4.getY()+gap,COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(l5);
		tf5.setBounds(tf4.getX(),l5.getY(),COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(tf5);
       	l6.setBounds(l5.getX(),l5.getY()+gap,COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(l6);
		tf6.setBounds(tf5.getX(),l6.getY(),COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(tf6);
		l7.setBounds(l6.getX(),l6.getY()+gap,COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(l7);
		tf7.setBounds(tf6.getX(),l7.getY(),COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(tf7);
		l8.setBounds(l7.getX(),l7.getY()+gap,COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(l8);
		tf8.setBounds(tf6.getX(),l8.getY(),COMP_WDTH,COMP_HGHT);purchaseDetailsPanel.add(tf8);
		
		//buttons at the bottom of the window
		bSave.setBounds(tf8.getWidth()+tf8.getY()+gap*2,tf8.getY()+gap,COMP_WDTH-100,COMP_HGHT);purchaseDetailsPanel.add(bSave);
		bClear.setBounds(bSave.getX(),bSave.getY()+gap,COMP_WDTH-100,COMP_HGHT);purchaseDetailsPanel.add(bClear);
		bExit.setBounds(bClear.getX(),bClear.getY()+gap,COMP_WDTH-100,COMP_HGHT);purchaseDetailsPanel.add(bExit);
		bUpdate.setBounds(bExit.getX(),bExit.getY()+gap,COMP_WDTH-100,COMP_HGHT);purchaseDetailsPanel.add(bUpdate);
		
		bUpdate.setEnabled(false);
		tf1.setEditable(false);
	}
	public void setComponentStatus()
	{
		labels = new ArrayList<>(Arrays.asList(l1,l2,l3,l4,l5,l6,l7,l8));
		dataFields =new ArrayList<>(Arrays.asList(tf1,tf2,tf3,tf4,tf5,tf6,tf7,tf8));
	}
	
	public void actionPerformed(ActionEvent e)
	{	
     	String buttonMssg = e.getActionCommand();
        setComponentStatus();
		sed.sendCurrentData(labels,dataFields,tableName);
			
			//FOR SAVE OPERATION
			if(e.getActionCommand().equals("SAVE"))
			{     
		       sed.processEnteredData(buttonMssg);
			}
			
			//FOR SEARCH OPERATION
			else if(e.getActionCommand().equals("SEARCH"))
			{
				bSave.setEnabled(false);
				bUpdate.setEnabled(true);
				
				sed.saveSearchInfo(tfSearch,l1.getText());
                sed.processEnteredData(buttonMssg);	
			}
			
			//FOR CLEAR OPERATION
			else if(e.getActionCommand().equals("CLEAR"))
			{
				tf1.setEditable(true);
				bUpdate.setEnabled(false);
				bSave.setEnabled(true);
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
			
			//FOR UPDATE OPERATION
			else if(e.getActionCommand().equals("UPDATE"))
			{
				
				sed.processEnteredData(buttonMssg);
				/*try
				{
					System.out.println(exeQuery);
				int choice = JOptionPane.showConfirmDialog(null,"Are you sure? You want to update the information");
				
                 if(choice==JOptionPane.YES_OPTION)
				 {
				  if(stmt.executeUpdate(exeQuery)>=1)
				   {
					   JOptionPane.showMessageDialog(null,"Information Updated!!");
				   }
				   else
				   {
					   JOptionPane.showMessageDialog(null,"Can not update information!!");
				   }
				 }
				}
				catch(Exception e3)
				{
					System.out.println(e3);
				}*/
			}
			
			//FOR EXIT OPERATION
			else if(e.getActionCommand().equals("EXIT"))
			{
		        /*int choice  = JOptionPane.showConfirmDialog(null,"Are you sure??"+ "\t"+"you want to exit?");
				if(choice==JOptionPane.YES_OPTION)
				{
				   
				}*/
			}
		}
		
		public void controlOperations(){
			bSave.addActionListener(this);
			bSearch.addActionListener(this);
			bUpdate.addActionListener(this);
			bExit.addActionListener(this);
			bClear.addActionListener(this);
			
		}
}

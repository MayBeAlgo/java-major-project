package sif.util;

import java.sql.*;
import java.util.*;
import java.util.List;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import sif.util.ResultSetAbstraction;
import sif.database.*;


public class SaveEventData
{
	ResultSetAbstraction rsa;
	ArrayList<JLabel> label = new ArrayList<>();
	ArrayList<JComponent> dataSet = new ArrayList<>();
    Map<String,String> enteredData = new LinkedHashMap<>();
	String action = "";
	String columnName,columnValue,tableName,searchID;
	int keyCount=1;
	int valueCount = 1;
	String genQuery ="";
	int idIndex = 0;
	String searchIdName;
	Map<String,List<String>> searchSet = new HashMap<>();
	
 
	 public void saveSearchInfo(JTextField searchBar,String searchIdName)
	 {
		searchID = searchBar.getText();
		this.searchIdName = searchIdName;
	 }
	 
	 public void sendCurrentData(ArrayList<JLabel> label,ArrayList<JComponent> dataSet,String tableName)
	 {
		 this.tableName = tableName;
		 this.label = label;
		 this.dataSet = dataSet;
	 }
	 
	public void processEnteredData(String actionMssg)
	{
		rsa = new ResultSetAbstraction();
		rsa.setTableName(tableName);
		System.out.println("LABEL SIZE ="+label.size());
			 action = actionMssg;
			/* for(int i = 0;i<label.size();i++)
			 {
				 JLabel lbl = label.get(i);
				 if(lbl==null)
				 {
					 System.out.println("null label found at index ="+i);
					 continue;
				 }
				 columnName = lbl.getText();
			 }*/
			 if(actionMssg.equals("SEARCH"))
			 {}
		 else
		 {
		 for(int i = 0 ; i<label.size() ; i++)
		 {
			 columnName = label.get(i).getText();
			 columnName = columnName.replace(" ","_");
			 if(dataSet.get(i) instanceof JComboBox)
			 {
				 columnValue = ((JComboBox<?>)dataSet.get(i)).getSelectedItem().toString();
			 }else if(dataSet.get(i) instanceof JTextField)
			 {
				//columnValue = ((JTextField)dataSet.get(i)).getText();
				JTextField tf = (JTextField)dataSet.get(i);
				
				//System.out.println(label.get(i).getText()+"=>"+tf.getText());
				columnValue = tf.getText();
			 }
			 else if(dataSet.get(i) instanceof JTextArea)
			 {
				 columnValue = ((JTextArea)dataSet.get(i)).getText();
			 }
			 enteredData.put(columnName,columnValue);
		 }
		 }
		 
		 genQuery = executeOperation();
		 executeQueries(genQuery);
	}
	
	private String executeOperation()
	{
		String saveData = "";
		if(action.equals("SAVE"))
		{
			int i=0;
			 saveData = "insert into "+tableName+"(";
			for(String key : enteredData.keySet())
			{
			 if(keyCount == enteredData.size())
			 {
				 saveData = saveData+key+") values(";
			 }else
			 {
				 saveData = saveData + key +",";
			 }
				
			 keyCount++;
		    }
		    for(String value : enteredData.values())
			{
				if(valueCount == enteredData.size())
				{
					saveData = saveData+"'"+value+"'"+");";
				}
				else
				{
					saveData = saveData+"'"+value+"'"+",";
				}
				valueCount++;
			}
			keyCount =1;
			valueCount =1;
	   }
	   else if(action.equals("UPDATE"))
		{
		    saveData = "update "+tableName+" set ";
			for(String key : enteredData.keySet())
			{
			 if(keyCount == enteredData.size())
			 {
				 saveData = saveData+key+"='"+enteredData.get(key)+"' where "+searchIdName.replace(" ","_")+"="+searchID;
			 }else
			 {
				 saveData = saveData + key +"='"+enteredData.get(key)+"',";
			 }
			 keyCount++;
		    }
			keyCount=1;
			System.out.println(saveData);
		}
		else if(action.equals("SEARCH"))
		{
			saveData = "select*from "+tableName+" where "+searchIdName.replace(" ","_")+"="+searchID;

			System.out.println(saveData);
	}
	return saveData;
}
	
	private void executeQueries(String exeQuery)
	{
		if(action.equals("SAVE"))
		{
		    try
			{	                                   
				if(ConnectDatabase.getUserStmt().executeUpdate(exeQuery)>=1)
				{
				   JOptionPane.showMessageDialog(null,"Information Saved!!");
				}
			}
			catch(Exception e1)
			{
				System.out.println(e1);
	     		JOptionPane.showMessageDialog(null,"Enter valid information!!");
			}
		}
		else if(action.equals("UPDATE"))
		{
			
			try
				{
				int choice = JOptionPane.showConfirmDialog(null,"Are you sure? You want to update the information");
				
                 if(choice==JOptionPane.YES_OPTION)
				 {
				  if(ConnectDatabase.getUserStmt().executeUpdate(exeQuery)>=1)
				   {
					   JOptionPane.showMessageDialog(null,"Information Updated!!");
				   }
				   else
				   {
					   JOptionPane.showMessageDialog(null,"Can not update information!!");
				   }
				 }
				}
				catch(Exception e2)
				{
					System.out.println(e2);
				}
		}
		else if(action.equals("SEARCH"))
		{
			int indexCount = 0;
			searchSet = rsa.getTableRecords();
			try
			{

			List<String> records = searchSet.get(searchID);
			System.out.println("records size:"+records.size()+"  dataSet size:"+dataSet.size());
			for(String i : records)
			{
				if(dataSet.get(indexCount) instanceof JTextField)
				{
					System.out.println(i);
					JTextField currentTF = (JTextField)dataSet.get(indexCount);
				    currentTF.setText(i);
				}
                indexCount++;
			}
			}
			catch(Exception e2)
			{
				JOptionPane.showMessageDialog(null,"ID NOT FOUND!!");
				e2.printStackTrace();
			}
		}
	}
}
	
	

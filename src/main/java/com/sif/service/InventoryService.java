package sif.services;

import swingitems.*;
import sif.gui.*;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.table.*;
import sif.dao.*;
import sif.records.*;

public class InventoryService
{
	private final String[] totalPurchasecolumns = {"No.","Product name","Product ID","Total purchases","stock remaining"};
	private final String[] totalProductcolumns = {"No.","Product name","Product ID","Category","Description"};
	
	DefaultTableModel model;
	JTable table;
	
	//constants
	private final String col_description = "description";
	private final String col_productName = "product_name";
	private final String col_productID = "product_id";
	private final String col_stockQuantity = "stock_quantity";
	private final String col_category = "category";
	
	
	//objects of helper classes
	ProductsDAO products = new ProductsDAO();
	
	ArrayList<String> productNames;
	ArrayList<String> productID;
	ArrayList<String> totalPurchases;
	ArrayList<String> stockQuantity;
	ArrayList<String> category;
	ArrayList<String> description;
	
	
	public InventoryService()
	{
		getDataOfProducts();
	}
	
	private void getDataOfProducts()
	{
		productNames = products.getAllProductData(col_productName);
		System.out.println(productNames);
		
		productID = products.getAllProductData(col_productID);
		System.out.println(productID);
		
		totalPurchases = products.getTotalPurchases();
		System.out.println(totalPurchases);
		
		stockQuantity = products.getAllProductData(col_stockQuantity);
		System.out.println(stockQuantity);
		
		category = products.getAllProductData(col_category);
		System.out.println(category);
		
		description = products.getAllProductData(col_description);
		System.out.println(description);
	     
	}
	
	//tabular data 
	public JTable totalPurchases()
	{		
		model  = new DefaultTableModel(totalPurchasecolumns,0);
		table = new JTable(model);
		
		int i = 0;
		while(i<productNames.size())
		{
			model.addRow(new Object[]{i+".",productNames.get(i),productID.get(i),totalPurchases.get(i),stockQuantity.get(i)});
			System.out.println("table row no."+i+ "->"+ productNames.get(i)+ " "+productID.get(i));
			i++;
		}
	    return table;	
	}

	public JTable totalProducts()
	{
		model  = new DefaultTableModel(totalProductcolumns,0);
		table = new JTable(model);
		
		int i = 0;
		while(i<productNames.size())
		{
			model.addRow(new Object[]{i+".",productNames.get(i),productID.get(i),category.get(i),description.get(i)});
			i++;
		}
	    return table;	
	}
	
	
	//access pre-built forms for data manipulation
	public boolean showProductEditOptions()
	{
		return true;
	}
}
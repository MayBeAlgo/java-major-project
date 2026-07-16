package sif.services;

import sif.gui.*;
import java.util.*;
import javax.swing.table.*;
import sif.dao.*;
import sif.records.*;
import javax.swing.*;

public class SalesService 
{	
	DefaultTableModel model;
	JTable table;
	
	//constants
	private final String col_salesNumber = "sales_number";
	private final String col_productName = "product_id";
	private final String col_salesQuantity = "sales_quantity";
	private final String col_salesPrice = "sales_price";
	private final String col_totalSales = "sales_quantity * sales_price as total_sales";
	private final String foreignKeyColumn = "product_name";
	
	
	private final String[] totalSalescolumns = {"No.",foreignKeyColumn,col_salesPrice,col_salesQuantity,"Total Sales"};
	
	//objects of helper classes
	SalesDetailsDAO sales = new SalesDetailsDAO();
	
	ArrayList<String> salesIDs;
	ArrayList<String> salesNumbers;
	ArrayList<String> supplierNumbers;
	ArrayList<String> stockItems;
	ArrayList<String> salesQuantity;
	ArrayList<String> salesPrices;
	ArrayList<String> totalSales;
	
	
	public SalesService()
	{
		getDataOfProducts();
	}
	
	private void getDataOfProducts()
	{
		salesPrices = sales.getAllSalesData(col_salesPrice);
		System.out.println(salesNumbers);
		
		stockItems = sales.getJoinedColumn(col_productName,foreignKeyColumn);          //getJoinedColumn(String foreignKey,String referencedColumnName)
		System.out.println(stockItems);
		
		salesQuantity = sales.getAllSalesData(col_salesQuantity);
		System.out.println(salesQuantity);
		
		totalSales = sales.getAllSalesData(col_totalSales);
		System.out.println(totalSales);
		 
	}
	public JTable totalSales()
	{
		model = new DefaultTableModel(totalSalescolumns,0);
		table = new JTable(model);
		
		int i = 0;
		while(i<stockItems.size())
		{
			model.addRow(new Object[]{i+".",stockItems.get(i),salesPrices.get(i),salesQuantity.get(i),totalSales.get(i)});
			i++;
		}
		
		return table;
	}
	
}
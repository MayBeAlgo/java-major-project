package sif.services;

import javax.swing.*;
import java.awt.*;
import javax.swing.table.*;

public class TableService
{
	public void enableSorting(JTable table)
	{
	   TableModel model = table.getModel();
		TableRowSorter sorter  = new TableRowSorter(model);
		table.setRowSorter(sorter);
	}
}
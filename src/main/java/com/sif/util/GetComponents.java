package swingitems;

import javax.swing.*;
import java.awt.*;
public class GetComponents 
{
    JLabel label;
	JButton button;
	JTextField txtfld;
	JPasswordField passfld;
	JComboBox<String> cmbx;
	ImageIcon icon;
	
    public JLabel createLabel(String title,int size)
	{
	  label = new JLabel(title);
	  label.setFont(new Font("serif",Font.BOLD,size));
	  return label;
    }
	public JLabel getLabelWithImage(String path)
	{
		icon = new ImageIcon(path);
		label = new JLabel(icon);
		return label;
	}
   
    public JButton createButton(String title,Color c,int textSize)
	{
	  button = new JButton(title);
	  button.setBackground(c);
	  button.setFont(new Font("serif",Font.BOLD,textSize));
	  return button;
    }
	
    public JTextField createTextField(String title)
	{
	   txtfld = new JTextField(title);
	   txtfld.setFont(new Font("serif",Font.BOLD,15));
	   return txtfld;
    }
	public JPasswordField createPasswordField(String title)
	{
	   passfld = new JPasswordField(title);
	   passfld.setFont(new Font("serif",Font.BOLD,15));
	   return passfld;
    }

    public JComboBox<String> createComboBox(String[] arr){
	   cmbx = new JComboBox<>(arr);
	   cmbx.setFont(new Font("serif",Font.BOLD,12));
	   return cmbx;
   }
}
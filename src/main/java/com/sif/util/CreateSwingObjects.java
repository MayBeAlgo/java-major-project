package utility;

import java.awt.*;
import javax.swing.*;

public class CreateSwingObjects extends JFrame{
	JFrame frame;
	JPanel panel;
	Font font;
	Dimension d;
	/* public JPanel createFrame(int FRAME_WIDTH,int FRAME_HEIGHT,String Title,Color colorName){
		
	   frame = new JFrame(Title);
	   frame.setSize(FRAME_WIDTH,FRAME_HEIGHT);
       frame.setLayout(null);
	   frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
	  
	                                                                       //this methd can be used but it slows down the swing component rendering speed
	   panel=new JPanel();    //panel definition
	   panel.setLayout(null);
	   panel.setBounds(0,0,FRAME_WIDTH,FRAME_HEIGHT);
	   panel.setBackground(colorName);
	  // panel.add(new JLabel("jello"));
	   frame.add(panel);
	   return panel;
	}*/
  /** public JComponent CreateComponents(JComponent COMP_OBJ,String Title){
	   JComponent comp = createObject(COMP_OBJ,Title);
	   return comp;
   }
   //this method implicitly gets called
   public JComponent createObject(JComponent local,String name){
	   if(local instanceof JButton){
		   local = new JButton(name);
		   local.setBackground(Color.white);
	   }
	   else if(local instanceof JLabel){
		   local = new JLabel(name);
	   }
	   else if(local instanceof JTextField){
		   local= new JTextField(name);
	   }
	   local.setForeground(Color.black);
	   d = local.getPreferredSize();
	   System.out.println(d);
	   local.setSize(d);
	   local.setFont(new Font("Arial",font.BOLD,15));
	   panel.add(local);
	   return local;
	   
	   //returns the objects with all properties defined like ,font,color,size,name etc.
   }*/
   public JLabel createLabel(String title){
	  JLabel label = new JLabel(title);
	   d = label.getPreferredSize();
	   label.setSize(d);
	   label.setFont(new Font("Arial",font.BOLD,16));
	   //System.out.println(d);
	   return label;
   }
    public JButton createButton(String title,Color c){
	  JButton button = new JButton(title);
	   d = button.getPreferredSize();
	   button.setSize(d);
	   button.setBackground(c);
	   button.setFont(new Font("Arial",font.BOLD,15));
	   return button;
   }
    public JTextField createTextField(){
	  JTextField txtfld = new JTextField();
	   d = txtfld.getPreferredSize();
	   txtfld.setSize(d);
	   txtfld.setFont(new Font("Arial",font.BOLD,15));
	   return txtfld;
   }
    public JCheckBox createCheckBox(String title){
	  JCheckBox cbx = new JCheckBox(title);
	   d = cbx.getPreferredSize();
	   cbx.setSize(d);
	   cbx.setFont(new Font("Arial",font.BOLD,12));
	   return cbx;
   }
    public JComboBox<String> createComboBox(String[] arr){
	  JComboBox<String> cmbx = new JComboBox<>(arr);
	   d = cmbx.getPreferredSize();
	   cmbx.setSize(d);
	   cmbx.setFont(new Font("Arial",font.BOLD,12));
	   return cmbx;
   }
}

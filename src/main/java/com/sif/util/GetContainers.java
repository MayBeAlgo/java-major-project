package swingitems;

import java.awt.*;
import javax.swing.*;

public class GetContainers extends JFrame
{
    JFrame frame1;
	JPanel panel;
	JInternalFrame iFrame;
	
   
   public JFrame getFrame(String title,int width,int height)
   {
     JFrame frame1 = new JFrame(title); 
     frame1.setLayout(null);
     frame1.setSize(width,height);
     frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);	
   
	  return frame1;
   }
   public JPanel getPanel(Color color)
   {
	  panel = new JPanel();
      panel.setLayout(null);
      panel.setBackground(color);
   
      return panel;
   }
   
   public JInternalFrame getInternalFrame(String title,int width,int height)
    {
	   iFrame = new JInternalFrame(title,false,true,false,true);
	   iFrame.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
	   iFrame.setSize(width,height);
	   iFrame.setBorder(null);
	   iFrame.setLayout(null);
	   return iFrame;
    }
   
}
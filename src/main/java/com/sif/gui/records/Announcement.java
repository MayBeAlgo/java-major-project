//turning SQL db table into swing form
//the form must have clear,save and exit buttons

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import utility.*;

public class Announcement{
	public static void main(String[] args){
		new AnnWindow();
	}
}
 class AnnWindow extends JFrame /*implements ActionListener,KeyListener*/{
	JLabel lbl1,lbl2,lbl3,lbl4,lbl5,lbl6,lbl7,lbl8;
	JTextField txtfld1,txtfld2,txtfld3,txtfld4;
	JFrame frame;
	Font defFont,font;
	JPanel panel;
	JCheckBox yes,no;
	int FRAME_WIDTH = 1000, FRAME_HEIGHT=800;
	CreateSwingObjects cso;
	
	public AnnWindow(){
		//to create frame pass frame width height and panel color
	cso.createFrame(1000,800);
	}
	/*For creating the frame
	 public void createFrame(){
		 
	   frame = new JFrame("Announcement");
	   frame.setSize(FRAME_WIDTH,FRAME_HEIGHT);
       frame.setLayout(null);
	   frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
	   
	   panel = new JPanel();
	   panel.setBounds(0,0,FRAME_WIDTH,FRAME_HEIGHT);
	   panel.setBackground(Color.orange);
	   panel.setLayout(null);
	   frame.add(panel);
	   frame.setVisible(true);
}*/
    /* public void addComponents(){
		 //objects
		 defFont = new Font("Arial",font.BOLD,16);
		 ButtonGroup bg = new ButtonGroup();
		 
		 //component instatiation
		 lbl1 = new JLabel("Announcement ID:");
		 lbl2 = new JLabel("Is_Active:");
		 yes = new JCheckBox("yes");
		 no = new JCheckBox("no");
		 lbl3 = new JLabel("Topic:");
		 lbl4 = new JLabel("Messsage:");
		 lbl5 = new JLabel("Language:");
		 lbl6 = new JLabel("Auto publish:");
		 
		 //setting bounds
		 lbl1.setBounds(200,50,200,40);
		 lbl2.setBounds(lbl1.getX(),lbl1.getY()+50,200,40);
		 yes.setBounds(lbl2.getX()+100,lbl2.getY()+10,50,20);
		 no.setBounds(yes.getX()+70,lbl2.getY()+10,50,20);
		 lbl3.setBounds(lbl2.getX(),lbl2.getY()+50,200,40);
		 lbl4.setBounds(lbl3.getX(),lbl3.getY()+50,200,40);
		 lbl5.setBounds(lbl4.getX(),lbl4.getY()+50,200,40);
		 lbl6.setBounds(lbl5.getX(),lbl5.getY()+50,200,40);
		  
		 //setting fonts
		 lbl1.setFont(defFont);
		 lbl2.setFont(defFont);
		 lbl3.setFont(defFont);
		 lbl4.setFont(defFont);
		 lbl5.setFont(defFont);
		 lbl6.setFont(defFont);
		 
		 //adding to window/panel
		 panel.add(lbl1);
		 panel.add(lbl2);  panel.add(yes); panel.add(no);
		 bg.add(yes);bg.add(no);
		 panel.add(lbl3);
		 panel.add(lbl4);
		 panel.add(lbl5);
		 panel.add(lbl6);
		 
	
	 }*/
}
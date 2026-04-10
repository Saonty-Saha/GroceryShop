package Classes;
import javax.swing.*;
import java.awt.*;
import java.awt.Font;
import java.awt.event.*;
import java.awt.Color;
import java.util.*;
import java.awt.Cursor;
import static javax.swing.JOptionPane.showMessageDialog;


public class Meat
{
	JFrame frame;
	JLabel l1,l2,l3,l4,l5,l6,l7;
	JButton b1,b2;
	JComboBox c1;
	ImageIcon i1;
	
	
	Meat()
	{
		//create frame
		frame = new JFrame("ESHOP");


        //construct component
        l1 = new JLabel("Product Details");
		l2 = new JLabel();
        l2.setIcon(new ImageIcon("image/meat.jpg"));
		l3 = new JLabel("Fresh Meat");
		l4 = new JLabel("Type: Chicken");
		l5 = new JLabel("Weight: 1kg");
		l6 = new JLabel("Price: 250tk");
		l7 = new JLabel("Quantity:");
        
		
		
		String quantity[] = {"1","2","3","4","5"};
		c1 = new JComboBox(quantity);
		
		
		
		b1 = new JButton();
		b1.setIcon(new ImageIcon("image/buy.png"));
		b2 = new JButton();
        b2.setIcon(new ImageIcon("image/back.jpg"));
		
		
		i1=new ImageIcon("image/Icon.jpg");
		
		
		
		//add components
		frame.add(l1);
		frame.add(l2);
		frame.add(l3);
		frame.add(l4);
		frame.add(l5);
		frame.add(l6);
		frame.add(l7);
		frame.add(c1);
		frame.add(b1);
		frame.add(b2);
		
		frame.setIconImage(i1.getImage());
		
		
		//set component bounds
        frame.getContentPane().setBackground(Color.LIGHT_GRAY);
		
		
		l1.setBounds(380,10, 800, 80);
        l1.setFont(new Font("Segoe UI", Font.BOLD, 40));
		l2.setBounds(100,200, 300, 200);
		l3.setBounds(420,200, 300, 30);
		l3.setFont(new Font("Segoe UI", Font.BOLD, 20));
		l4.setBounds(420,240, 300, 30);
		l4.setFont(new Font("Segoe UI", Font.PLAIN, 20));
		l5.setBounds(420,270, 300, 30);
		l5.setFont(new Font("Segoe UI", Font.PLAIN, 20));
		l6.setBounds(420,300, 300, 30);
		l6.setFont(new Font("Segoe UI", Font.PLAIN, 20));
		l7.setBounds(420,330, 300, 30);
		l7.setFont(new Font("Segoe UI", Font.PLAIN, 20));
		
		
		c1.setBounds(505,340,60,20);
		
		b1.setBounds(420,370,170,30);
		b2.setBounds(30,500, 40, 40);
		
		
		
		b2.setCursor(new Cursor(Cursor.HAND_CURSOR));
		
		
		//frame properties
        frame.setSize (1050, 600);
		frame.setLocationRelativeTo(null);
        frame.setLayout (null);
		frame.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
        frame.getContentPane();
        frame.setVisible (true);
		
		
		
		b2.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {

                if (e.getSource() == b2) 
                {
                    new Groceries();
                    frame.setVisible(false);
                }
            }
        });
		
		
	}

}
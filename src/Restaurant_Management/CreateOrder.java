package Restaurant_Management;


 import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;
import java.util.Random;

public class CreateOrder extends JFrame implements ActionListener 
{
    JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11;
    JTextField tf1,tf2,tf3,tf4,tf5,tf6;
    JPanel p1,p2,p3;
    JButton bt1,bt2;
    Choice ch1,ch2,ch3;
    Font f,f1;
    
    CreateOrder()
    {
        super("CREATE ORDER");
        setLocation(50,10);
        setSize(800,650);
        
        f=new Font("Arial",Font.BOLD,25);
        f1=new Font("Arial",Font.BOLD,18);
        
        ch1=new Choice();
        try
         {
             Connectionclass obj=new Connectionclass();
             String g="select distinct source from item";
             ResultSet rest=obj .stm.executeQuery(g);
             while(rest.next())
             {
                 ch1.add(rest.getString("source"));
             }
             
         }
         catch(Exception ex)
         {
             ex.printStackTrace();
         }
        
        ch1.setFont(f1);
        
        l1=new JLabel("Create Order");
        l1.setHorizontalAlignment(JLabel.CENTER);
        l1.setFont(f);
        
         l2=new JLabel("Order ID");
         l3=new JLabel("Item Source");
         l4=new JLabel("Item Name");
         l5=new JLabel("Employee Username");
         l6=new JLabel("Employee Name");
         l7=new JLabel("Price for one");
         l8=new JLabel("Customer Name");
         l9=new JLabel("Customer Phone");
         l10=new JLabel("NO.of Item");
         
         l2.setFont(f1);
         l3.setFont(f1);
         l4.setFont(f1);
         l5.setFont(f1);
         l6.setFont(f1);
         l7.setFont(f1);
         l8.setFont(f1);
         l9.setFont(f1);
         l10.setFont(f1);
         
         tf1=new JTextField();
         tf2=new JTextField();
         tf3=new JTextField();
         tf4=new JTextField();
         tf5=new JTextField();
         tf6=new JTextField();
         
        tf1.setFont(f1);
        tf2.setFont(f1);
        tf3.setFont(f1);
        tf4.setFont(f1);
        tf5.setFont(f1);
        tf6.setFont(f1);
        tf1.setEditable(false);
        tf2.setEditable(false);
        tf3.setEditable(false);
        
        bt1=new JButton("Confirm");
        bt2=new JButton("Cancel");
        
          bt1.setFont(f1);
          bt2.setFont(f1);
           
bt1.setBackground(new Color(0, 123, 255)); // Bootstrap blue
bt1.setForeground(Color.WHITE);
bt1.setOpaque(true);
bt1.setContentAreaFilled(true);

bt2.setBackground(new Color(220, 220, 220));
bt2.setForeground(Color.BLACK);
bt2.setOpaque(true);
bt2.setContentAreaFilled(true);



           
          bt1.addActionListener(this);
          bt2.addActionListener(this);
          
          ch2=new Choice();
          try
         {
             Connectionclass obj=new Connectionclass();
             String g="select * from employee";
             ResultSet rest=obj .stm.executeQuery(g);
             while(rest.next())
             {
                 ch2.add(rest.getString("username"));
             }
             
         }
         catch(Exception ex)
         {
             ex.printStackTrace();
         }
        
        ch2.setFont(f1);
        
        ch3=new Choice();
        ch1.addMouseListener(new MouseAdapter()
        {
            
            
            public void mouseClicked(MouseEvent arg0)
            { 
                ch3.removeAll();
                try
                {
                    Connectionclass obj=new Connectionclass();
                    String source=ch1.getSelectedItem();
                    String g="select * from item where source='"+source+"'";
                    ResultSet rest1=obj.stm.executeQuery(g);
                    while(rest1.next())
                    {
                        ch3.add(rest1.getString("ItemName"));
                      
                        
                    }
                }
                catch(Exception ex)
       {
           ex.printStackTrace();
       }
            }
        
  
        });
        
        ch3.addMouseListener(new MouseAdapter()
        {
            
            
            public void mouseClicked(MouseEvent arg0)
            { 
                
                try
                {
                    Connectionclass obj=new Connectionclass();
                    String source=ch1.getSelectedItem();
                    String Item_name=ch3.getSelectedItem();
                    String g="select * from item where source='"+source+"'and ItemName='"+Item_name+"'";
                    ResultSet rest=obj.stm.executeQuery(g);
                    while(rest.next())
                    {
                        tf3.setText(rest.getString("price"));
                      
                        
                    }
                }
                catch(Exception ex)
       {
           ex.printStackTrace();
       }
            }
        
  
        });
        
        ch2.addMouseListener(new MouseAdapter()
        {
            
            
            public void mouseClicked(MouseEvent arg0)
            { 
                
                try
                {
                    Connectionclass obj=new Connectionclass();
                    String username=ch2.getSelectedItem();
  
                    String g="select * from item where username='"+username+"'";
                    ResultSet rest=obj.stm.executeQuery(g);
                    while(rest.next())
                    {
                        tf2.setText(rest.getString("name"));
                      
                        
                    }
                }
                catch(Exception ex)
       {
           ex.printStackTrace();
       }
            }
        
  
        });
        
        Random r=new Random();
       tf1.setText(""+Math.abs(r.nextInt()%100000));
       tf1.setForeground(Color.red);
       tf1.setEditable(false);
       tf3.setEditable(false);
       
        p1=new JPanel();
        p1.setLayout(new GridLayout (1,1,10,10));
        p1.add(l1);
        
          p2=new JPanel();
          p2.setLayout(new GridLayout(10,2,10,10));
          p2.add(l2);
          p2.add(tf1);
          p2.add(l3);
          p2.add(ch1);
          p2.add(l4);
          p2.add(ch3);
          p2.add(l5);
          p2.add(ch2);
          p2.add(l6);
          p2.add(tf2);
          p2.add(l7);
          p2.add(tf3);
          p2.add(l8);
          p2.add(tf4);
          p2.add(l9);
          p2.add(tf5);
          p2.add(l10);
          p2.add(tf6);
          p2.add(bt1);
          p2.add(bt2);
          
          
       ImageIcon img = new ImageIcon(ClassLoader.getSystemResource("Restaurant_Management/Icon/Fastfood.jpg")); 
       Image i1=img.getImage().getScaledInstance(370,350,Image.SCALE_SMOOTH);
       ImageIcon img1=new ImageIcon(i1);
       l11=new JLabel(img1);
       
          p3=new JPanel();
          p3.setLayout(new GridLayout(1,1,10,10));
          p3.add(l11);
          
          setLayout(new BorderLayout(10,10));
          add(p1,"North");
          add(p2,"Center");
          add(p3,"West");
    }
    
    public void actionPerformed(ActionEvent e) 
    {
        if(e.getSource() == bt1)
        {
            String order_Id=tf1.getText();
            String source=ch1.getSelectedItem();
            String item_name=ch3.getSelectedItem();
            String username=ch2.getSelectedItem();
            String name=tf2.getText();
            float price=Float.parseFloat(tf3.getText());
            String cname=tf4.getText();
            String phone =tf5.getText();
            float no_item=Float.parseFloat(tf6.getText());
            float total_price=price * no_item;
            
            if(cname.isEmpty()|| phone.isEmpty() )
            {
                JOptionPane.showMessageDialog(null,"Fill all queries.");
 
            }
            else{
                try
                {
                    Connectionclass obj=new Connectionclass();
                    String g="insert into OrderItem values('"+order_Id+"','"+source+"','"+item_name+"','"+username+"','"+name+"','"+price+"','"+cname+"','"+phone+"','"+no_item+"','"+total_price+"') ";
                    int aa=obj.stm.executeUpdate(g);
                    if(aa==1)
                    {
                        JOptionPane.showMessageDialog(null,"Order placed.");
                        this.setVisible(false);
                    }
                    else
                    {
                         JOptionPane.showMessageDialog(null,"Fill all queries.");
                       
                    }
                    
                }
                catch(Exception ex)
       {
           ex.printStackTrace();
       }            
        }
        }
        if(e.getSource()==bt2)
        {
            this.setVisible(false);
        }
    }
    
    public static void main(String[] args)
    {
        try {
    UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
} catch (Exception e) {
    e.printStackTrace();
}

        new CreateOrder().setVisible(true);
        
    }
}

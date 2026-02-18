
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PinChange extends JFrame implements ActionListener {
    JButton change,back;
    JPasswordField repin,pin;
    String pinnumber;
    PinChange(String pinnumber){
        this.pinnumber = pinnumber;
        setSize(900,900);
        setLocation(350,10);
        setTitle("Pin Change");
        getContentPane().setBackground(Color.white);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);
        
        JLabel text = new JLabel("Change your pin");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System",Font.BOLD,18));
        text.setBounds(250,280,500,30);
        image.add(text);
        
        JLabel pintext = new JLabel("New pin");
        pintext.setForeground(Color.WHITE);
        pintext.setFont(new Font("System",Font.BOLD,18));
        pintext.setBounds(165,320,180,30);
        image.add(pintext);
        
         pin = new JPasswordField();
//        pin.setForeground(Color.WHITE);
        pin.setFont(new Font("Raleway",Font.BOLD,18));
        pin.setBounds(330,320,180,25);
        image.add(pin);
                
         JLabel repintext = new JLabel("Confirm  pin");
        repintext.setForeground(Color.WHITE);
        repintext.setFont(new Font("System",Font.BOLD,18));
        repintext.setBounds(165,360,180,30);
        image.add(repintext);
        
         repin = new JPasswordField();
//        repin.setForeground(Color.WHITE);
        repin.setFont(new Font("Raleway",Font.BOLD,18));
        repin.setBounds(330,360,180,25);
        image.add(repin);
        
        change = new JButton("Change");
//        change.setBackground(Color.black);
//        change.setForeground(Color.white);
        change.setBounds(355,485,150,30);
        change.addActionListener(this);
        image.add(change);
        
        back = new JButton("back");
//        back.setBackground(Color.black);
//        back.setForeground(Color.white);
        back.setBounds(355,520,150,30);
        back.addActionListener(this);
        image.add(back);
                       
        setUndecorated(true);
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae){
         if(ae.getSource()==change){
                    
        try{
            String npin = pin.getText();
            String rpin = repin.getText();
            if(!npin.equals(rpin)){
                JOptionPane.showMessageDialog(null,"Entered Pin does not match");
                return;
            }
            if(npin.equals("")){
                JOptionPane.showMessageDialog(null,"Please Enter Pin");
            }
            if(rpin.equals("")){
                JOptionPane.showMessageDialog(null,"Please Enter Re-Pin");
            }
            Conn c = new Conn();
            String query1 = "update bank set pin = '"+rpin+"' where pin = '"+pinnumber+"'";
            String query2 = "update login set Pin_Code = '"+rpin+"' where Pin_Code = '"+pinnumber+"'";
            String query3 = "update signupthree set Pin_Code = '"+rpin+"' where Pin_Code = '"+pinnumber+"'";
           
            c.s.executeUpdate(query1);
            c.s.executeUpdate(query2);
            c.s.executeUpdate(query3);
            
            JOptionPane.showMessageDialog(null,"Pin Changed Successfully");
            setVisible(false);
            new Transaction(rpin).setVisible(true);
        }   
        catch(Exception e){
            System.out.println(e);
        }
   }
        else if(ae.getSource()==back){
        setVisible(false);
        new Transaction(pinnumber).setVisible(true);
        }
    }
            
       public static void main(String[]arg){
           new PinChange("");
    }    
}

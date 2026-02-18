
package bank.management.system;

import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.sql.*;


 
public class MiniStatement extends JFrame {
    String pinnumber;
    public MiniStatement(String pinnumber){
        this.pinnumber= pinnumber;
          setSize(400,600);
        setLocation(20,20);
        setTitle("Mini Statement");
        getContentPane().setBackground(Color.white);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        
        JLabel text = new JLabel();
        
        add(text);
        
        JLabel bank = new JLabel("SBI BANK");
        bank.setBounds(150,20,100,20);
        add(bank);
        
        JLabel card = new JLabel();
        card.setBounds(20,80,300,20);
        add(card);
        
        JLabel bal = new JLabel();
        bal.setBounds(20,400,300,20);
        add(bal);
        
        try{
            Conn conn = new Conn();
            int balance = 0;
           ResultSet rs= conn.s.executeQuery("select * from login where Pin_Code = '"+pinnumber+"'");
           while(rs.next()){
               card.setText("Card Number:" + rs.getString("Card_no").substring(0,4) + "XXXXXXXX" +rs.getString("Card_no").substring(12));
           }
            if(rs.getString("type").equals("deposit")){
                        balance += Integer.parseInt(rs.getString("amount"));
                    }
                    else{
                       balance-=Integer.parseInt(rs.getString("amount"));
                    }
          bal.setText("your total balance is " + balance);
           new Transaction(pinnumber).setVisible(true);
        }
             
            catch(Exception e){
                    System.out.println(e);
                    }
        try{
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("Select * from bank where pin = '"+pinnumber+"' ");
            while(rs.next()){
               text.setText(text.getText()+ "<html>" + rs.getString("date") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" +  rs.getString("type") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" +  rs.getString("amount") +"<br><br><html>" ); 
            }
             
        }
        catch(Exception e){
            System.out.println(e);
        }
        text.setBounds(20,140,400,200);
        setVisible(true);
    }
    public static void main(String[]arg){
        new MiniStatement("");
    }
}

package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.sql.*;

public class FastCash extends JFrame implements ActionListener {

    JButton btn100, btn500, btn1000, btn2000, btn5000, btn10000, backBtn;
    String pinNumber;

    public FastCash(String pinNumber) {
        this.pinNumber = pinNumber;

        setSize(900, 900);
        setLocation(350, 10);
        setTitle("Fast Cash");
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Select Withdrawal Amount");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("Raleway", Font.BOLD, 28));
        text.setBounds(180, 270, 700, 60);
        image.add(text);

        // Buttons
        btn100 = createButton("Rs.100", 170, 415, image);
        btn500 = createButton("Rs.500", 355, 415, image);
        btn1000 = createButton("Rs.1000", 170, 450, image);
        btn2000 = createButton("Rs.2000", 355, 450, image);
        btn5000 = createButton("Rs.5000", 170, 485, image);
        btn10000 = createButton("Rs.10000", 355, 485, image);

        backBtn = new JButton("Back");
        backBtn.setBounds(355, 520, 150, 30);
        backBtn.setBackground(Color.BLACK);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        image.add(backBtn);

        setUndecorated(true);
        setVisible(true);
    }

    private JButton createButton(String text, int x, int y, JLabel parent) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 150, 30);
        btn.setBackground(Color.BLACK);
        btn.setForeground(Color.WHITE);
        btn.addActionListener(this);
        parent.add(btn);
        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == backBtn) {
            setVisible(false);
            new Transaction(pinNumber).setVisible(true);
            return;
        }

        JButton clickedBtn = (JButton) ae.getSource();
        String amountText = clickedBtn.getText().replace("Rs.", "").trim();
        int amount = Integer.parseInt(amountText);

        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM bank WHERE pin='" + pinNumber + "'");
            int balance = 0;
            while (rs.next()) {
                if (rs.getString("type").equalsIgnoreCase("deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }

            if (balance < amount) {
                JOptionPane.showMessageDialog(null, "Insufficient Balance");
                return;
            }

            Date date = new Date();
            String query = "INSERT INTO bank(pin, date, type, amount) VALUES('" +
                    pinNumber + "','" + date + "','withdrawal','" + amount + "')";
            c.s.executeUpdate(query);

            JOptionPane.showMessageDialog(null, "Rs. " + amount + " debited successfully");
            setVisible(false);
            new Transaction(pinNumber).setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new FastCash("");
    }
}

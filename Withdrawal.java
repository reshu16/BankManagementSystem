package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Withdrawal extends JFrame implements ActionListener {

    JButton withdrawBtn, backBtn;
    JTextField amountField;
    String pinNumber;

    public Withdrawal(String pinNumber) {

        this.pinNumber = pinNumber;

        setSize(900, 900);
        setLocation(350, 10);
        setTitle("Withdrawal");
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Enter the amount you want to withdraw");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("Raleway", Font.BOLD, 20));
        text.setBounds(170, 300, 450, 30);
        image.add(text);

        amountField = new JTextField();
        amountField.setFont(new Font("Raleway", Font.BOLD, 24));
        amountField.setBounds(170, 350, 320, 35);
        image.add(amountField);

        withdrawBtn = new JButton("Withdraw");
        withdrawBtn.setBounds(355, 485, 150, 30);
        withdrawBtn.addActionListener(this);
        image.add(withdrawBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(355, 520, 150, 30);
        backBtn.addActionListener(this);
        image.add(backBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == withdrawBtn) {

            String amountText = amountField.getText().trim();

            if (amountText.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter the amount");
                return;
            }

            int amount;
            try {
                amount = Integer.parseInt(amountText);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Please enter a valid number");
                return;
            }

            if (amount <= 0) {
                JOptionPane.showMessageDialog(null, "Amount must be greater than zero");
                return;
            }

            try {
                Conn c = new Conn();

                // 🔹 Calculate balance
                int balance = 0;
                String query = "SELECT type, amount FROM bank WHERE pin = '" + pinNumber + "'";
                var rs = c.s.executeQuery(query);

                while (rs.next()) {
                    if (rs.getString("type").equalsIgnoreCase("deposit")) {
                        balance += rs.getInt("amount");
                    } else {
                        balance -= rs.getInt("amount");
                    }
                }

                if (balance < amount) {
                    JOptionPane.showMessageDialog(null, "Insufficient balance");
                    return;
                }

                Date date = new Date();
                String insert =
                    "INSERT INTO bank(pin, date, type, amount) VALUES('" +
                    pinNumber + "','" + date + "','withdrawal','" + amount + "')";

                c.s.executeUpdate(insert);

                JOptionPane.showMessageDialog(
                        null, "Rs. " + amount + " withdrawn successfully");

                setVisible(false);
                new Transaction(pinNumber).setVisible(true);

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == backBtn) {
            setVisible(false);
            new Transaction(pinNumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Withdrawal("");
    }
}

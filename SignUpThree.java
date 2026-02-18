package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class SignUpThree extends JFrame implements ActionListener {

    JRadioButton saving, fixed, current, recurring;
    JCheckBox atm, email, mobile, cheques;
    JButton cancel, submit;

    public SignUpThree() {

        setTitle("Account Details");
        setSize(850, 800);
        setLocation(350, 10);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel page = new JLabel("Page 3 : Account Details");
        page.setFont(new Font("Raleway", Font.BOLD, 36));
        page.setBounds(200, 30, 600, 60);
        add(page);

        JLabel accountTypeLbl = new JLabel("Account Type");
        accountTypeLbl.setFont(new Font("Raleway", Font.BOLD, 28));
        accountTypeLbl.setBounds(200, 120, 400, 30);
        add(accountTypeLbl);

        saving = new JRadioButton("Saving Account");
        saving.setBounds(200, 170, 250, 30);
        saving.setBackground(Color.WHITE);
        add(saving);

        fixed = new JRadioButton("Fixed Deposit Account");
        fixed.setBounds(450, 170, 300, 30);
        fixed.setBackground(Color.WHITE);
        add(fixed);

        current = new JRadioButton("Current Account");
        current.setBounds(200, 220, 250, 30);
        current.setBackground(Color.WHITE);
        add(current);

        recurring = new JRadioButton("Recurring Deposit Account");
        recurring.setBounds(450, 220, 300, 30);
        recurring.setBackground(Color.WHITE);
        add(recurring);

        ButtonGroup accountGroup = new ButtonGroup();
        accountGroup.add(saving);
        accountGroup.add(fixed);
        accountGroup.add(current);
        accountGroup.add(recurring);

        JLabel services = new JLabel("Services Required");
        services.setFont(new Font("Raleway", Font.BOLD, 28));
        services.setBounds(200, 280, 400, 30);
        add(services);

        atm = new JCheckBox("ATM Card");
        atm.setBounds(200, 330, 200, 30);
        atm.setBackground(Color.WHITE);
        add(atm);

        email = new JCheckBox("Email & SMS Alerts");
        email.setBounds(450, 330, 300, 30);
        email.setBackground(Color.WHITE);
        add(email);

        mobile = new JCheckBox("Mobile Banking");
        mobile.setBounds(200, 380, 200, 30);
        mobile.setBackground(Color.WHITE);
        add(mobile);

        cheques = new JCheckBox("Cheque Book");
        cheques.setBounds(450, 380, 200, 30);
        cheques.setBackground(Color.WHITE);
        add(cheques);

        submit = new JButton("Submit");
        submit.setBounds(250, 480, 150, 35);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(450, 480, 150, 35);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == cancel) {
            setVisible(false);
            new Login().setVisible(true);
            return;
        }

        String accountType = null;
        if (saving.isSelected()) accountType = "Saving";
        else if (fixed.isSelected()) accountType = "Fixed";
        else if (current.isSelected()) accountType = "Current";
        else if (recurring.isSelected()) accountType = "Recurring";

        if (accountType == null) {
            JOptionPane.showMessageDialog(null, "Please select an account type");
            return;
        }

        String facilities = "";
        if (atm.isSelected()) facilities += "ATM Card, ";
        if (email.isSelected()) facilities += "Email/SMS, ";
        if (mobile.isSelected()) facilities += "Mobile Banking, ";
        if (cheques.isSelected()) facilities += "Cheque Book, ";

        if (facilities.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Select at least one service");
            return;
        }

        facilities = facilities.substring(0, facilities.length() - 2);

        Random rand = new Random();
        String cardNo = "4356" + (100000000000L + Math.abs(rand.nextLong()) % 900000000000L);
        String pin = String.valueOf(rand.nextInt(9000) + 1000);

        try {
            Conn c = new Conn();

            String query1 =
                "INSERT INTO signupthree(account_type, card_no, pin, facilities) " +
                "VALUES('" + accountType + "','" + cardNo + "','" + pin + "','" + facilities + "')";

            String query2 =
                "INSERT INTO login(card_no, pin) VALUES('" + cardNo + "','" + pin + "')";

            c.s.executeUpdate(query1);
            c.s.executeUpdate(query2);

            JOptionPane.showMessageDialog(null,
                    "Account Created Successfully\n\nCard Number: " + cardNo + "\nPIN: " + pin);

            setVisible(false);
            new Login().setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SignUpThree();
    }
}

package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Transaction extends JFrame implements ActionListener {

    JButton depositBtn, withdrawalBtn, fastCashBtn,
            balanceEnquiryBtn, miniStatementBtn, exitBtn, pinChangeBtn;

    String pinNumber;

    public Transaction(String pinNumber) {

        this.pinNumber = pinNumber;

        setTitle("ATM Transactions");
        setSize(900, 900);
        setLocation(350, 10);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(true);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Select Your Transaction");
        text.setFont(new Font("Raleway", Font.BOLD, 28));
        text.setBounds(180, 270, 700, 60);
        text.setForeground(Color.WHITE);
        image.add(text);

        depositBtn = new JButton("Deposit");
        depositBtn.setBounds(170, 415, 150, 30);
        depositBtn.addActionListener(this);
        image.add(depositBtn);

        withdrawalBtn = new JButton("Withdrawal");
        withdrawalBtn.setBounds(355, 415, 150, 30);
        withdrawalBtn.addActionListener(this);
        image.add(withdrawalBtn);

        miniStatementBtn = new JButton("Mini Statement");
        miniStatementBtn.setBounds(170, 450, 150, 30);
        miniStatementBtn.addActionListener(this);
        image.add(miniStatementBtn);

        pinChangeBtn = new JButton("PIN Change");
        pinChangeBtn.setBounds(355, 450, 150, 30);
        pinChangeBtn.addActionListener(this);
        image.add(pinChangeBtn);

        balanceEnquiryBtn = new JButton("Balance Enquiry");
        balanceEnquiryBtn.setBounds(170, 485, 150, 30);
        balanceEnquiryBtn.addActionListener(this);
        image.add(balanceEnquiryBtn);

        fastCashBtn = new JButton("Fast Cash");
        fastCashBtn.setBounds(355, 485, 150, 30);
        fastCashBtn.addActionListener(this);
        image.add(fastCashBtn);

        exitBtn = new JButton("Exit");
        exitBtn.setBounds(265, 520, 150, 30);
        exitBtn.addActionListener(this);
        image.add(exitBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == exitBtn) {
            System.exit(0);

        } else if (ae.getSource() == depositBtn) {
            setVisible(false);
            new Deposit(pinNumber).setVisible(true);

        } else if (ae.getSource() == withdrawalBtn) {
            setVisible(false);
            new Withdrawal(pinNumber).setVisible(true);

        } else if (ae.getSource() == fastCashBtn) {
            setVisible(false);
            new FastCash(pinNumber).setVisible(true);

        } else if (ae.getSource() == pinChangeBtn) {
            setVisible(false);
            new PinChange(pinNumber).setVisible(true);

        } else if (ae.getSource() == balanceEnquiryBtn) {
            setVisible(false);
            new BalanceEnquiry(pinNumber).setVisible(true);

        } else if (ae.getSource() == miniStatementBtn) {
            new MiniStatement(pinNumber).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Transaction("");
    }
}

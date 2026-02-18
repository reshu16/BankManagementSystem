package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;

public class SignupOne extends JFrame implements ActionListener {

    long random;
    JTextField nameField, fnameField, emailField, addressField, pinField;
    JButton next;
    JRadioButton male, female;
    JDateChooser dateChooser;

    SignupOne() {

        Random ran = new Random();
        random = Math.abs((ran.nextLong() % 9000L) + 1000L);

        setTitle("User Details");
        setSize(850, 800);
        setLocation(350, 10);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel formno = new JLabel("Application Form No: " + random);
        formno.setFont(new Font("Raleway", Font.BOLD, 36));
        formno.setBounds(140, 20, 600, 60);
        add(formno);

        JLabel personDetails = new JLabel("Page 1 : Personal Details");
        personDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        personDetails.setBounds(280, 90, 400, 30);
        add(personDetails);

        JLabel name = new JLabel("Name:");
        name.setFont(new Font("Raleway", Font.BOLD, 20));
        name.setBounds(100, 140, 150, 30);
        add(name);

        nameField = new JTextField();
        nameField.setFont(new Font("Raleway", Font.PLAIN, 14));
        nameField.setBounds(300, 140, 400, 30);
        add(nameField);

        JLabel fname = new JLabel("Father's Name:");
        fname.setFont(new Font("Raleway", Font.BOLD, 20));
        fname.setBounds(100, 200, 200, 30);
        add(fname);

        fnameField = new JTextField();
        fnameField.setFont(new Font("Raleway", Font.PLAIN, 14));
        fnameField.setBounds(300, 200, 400, 30);
        add(fnameField);

        JLabel dob = new JLabel("Date of Birth:");
        dob.setFont(new Font("Raleway", Font.BOLD, 20));
        dob.setBounds(100, 250, 200, 30);
        add(dob);

        dateChooser = new JDateChooser();
        dateChooser.setBounds(300, 250, 200, 30);
        add(dateChooser);

        JLabel gender = new JLabel("Gender:");
        gender.setFont(new Font("Raleway", Font.BOLD, 20));
        gender.setBounds(100, 300, 150, 30);
        add(gender);

        male = new JRadioButton("Male");
        male.setBackground(Color.WHITE);
        male.setBounds(300, 300, 80, 30);
        add(male);

        female = new JRadioButton("Female");
        female.setBackground(Color.WHITE);
        female.setBounds(420, 300, 100, 30);
        add(female);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        JLabel email = new JLabel("Email:");
        email.setFont(new Font("Raleway", Font.BOLD, 20));
        email.setBounds(100, 360, 150, 30);
        add(email);

        emailField = new JTextField();
        emailField.setFont(new Font("Raleway", Font.PLAIN, 14));
        emailField.setBounds(300, 360, 400, 30);
        add(emailField);

        JLabel address = new JLabel("Address:");
        address.setFont(new Font("Raleway", Font.BOLD, 20));
        address.setBounds(100, 410, 150, 30);
        add(address);

        addressField = new JTextField();
        addressField.setFont(new Font("Raleway", Font.PLAIN, 14));
        addressField.setBounds(300, 410, 400, 30);
        add(addressField);

        JLabel pincode = new JLabel("Pincode:");
        pincode.setFont(new Font("Raleway", Font.BOLD, 20));
        pincode.setBounds(100, 460, 150, 30);
        add(pincode);

        pinField = new JTextField();
        pinField.setFont(new Font("Raleway", Font.PLAIN, 14));
        pinField.setBounds(300, 460, 400, 30);
        add(pinField);

        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBounds(620, 660, 80, 30);
        next.addActionListener(this);
        add(next);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        String formno = String.valueOf(random);
        String name = nameField.getText().trim();
        String fname = fnameField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();
        String pin = pinField.getText().trim();

        String dob = "";
        if (dateChooser.getDate() != null) {
            dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        }

        String gender = null;
        if (male.isSelected()) {
            gender = "Male";
        } else if (female.isSelected()) {
            gender = "Female";
        }

        if (name.isEmpty() || fname.isEmpty() || dob.isEmpty() ||
            gender == null || email.isEmpty() || address.isEmpty() || pin.isEmpty()) {

            JOptionPane.showMessageDialog(null, "All fields are mandatory");
            return;
        }

        try {
            Conn c = new Conn();
            String query =
                "INSERT INTO signup(formno, name, fname, dob, gender, email, address, pin) " +
                "VALUES('" + formno + "','" + name + "','" + fname + "','" +
                dob + "','" + gender + "','" + email + "','" + address + "','" + pin + "')";
            c.s.executeUpdate(query);

            setVisible(false);
            new SignUpTwo().setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SignupOne();
    }
}

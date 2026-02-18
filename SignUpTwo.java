package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignUpTwo extends JFrame implements ActionListener {

    JTextField educationField, occupationField, aadharField, panField;
    JRadioButton yes, no;
    JComboBox<String> income;
    JButton submit;

    public SignUpTwo() {

        setTitle("Additional Details");
        setSize(850, 800);
        setLocation(350, 10);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel formno = new JLabel("Page 2 : Additional Details");
        formno.setFont(new Font("Raleway", Font.BOLD, 36));
        formno.setBounds(180, 30, 600, 60);
        add(formno);

        JLabel education = new JLabel("Educational Qualification:");
        education.setFont(new Font("Raleway", Font.BOLD, 20));
        education.setBounds(100, 140, 300, 30);
        add(education);

        educationField = new JTextField();
        educationField.setBounds(400, 140, 350, 30);
        add(educationField);

        JLabel occupationLbl = new JLabel("Occupation:");
        occupationLbl.setFont(new Font("Raleway", Font.BOLD, 20));
        occupationLbl.setBounds(100, 200, 200, 30);
        add(occupationLbl);

        occupationField = new JTextField();
        occupationField.setBounds(400, 200, 350, 30);
        add(occupationField);

        JLabel aadhar = new JLabel("Aadhar Number:");
        aadhar.setFont(new Font("Raleway", Font.BOLD, 20));
        aadhar.setBounds(100, 260, 200, 30);
        add(aadhar);

        aadharField = new JTextField();
        aadharField.setBounds(400, 260, 350, 30);
        add(aadharField);

        JLabel pan = new JLabel("PAN Number:");
        pan.setFont(new Font("Raleway", Font.BOLD, 20));
        pan.setBounds(100, 320, 200, 30);
        add(pan);

        panField = new JTextField();
        panField.setBounds(400, 320, 350, 30);
        add(panField);

        JLabel senior = new JLabel("Senior Citizen:");
        senior.setFont(new Font("Raleway", Font.BOLD, 20));
        senior.setBounds(100, 380, 200, 30);
        add(senior);

        yes = new JRadioButton("Yes");
        yes.setBackground(Color.WHITE);
        yes.setBounds(400, 380, 70, 30);
        add(yes);

        no = new JRadioButton("No");
        no.setBackground(Color.WHITE);
        no.setBounds(500, 380, 70, 30);
        add(no);

        ButtonGroup citizenGroup = new ButtonGroup();
        citizenGroup.add(yes);
        citizenGroup.add(no);

        JLabel salary = new JLabel("Income:");
        salary.setFont(new Font("Raleway", Font.BOLD, 20));
        salary.setBounds(100, 440, 200, 30);
        add(salary);

        String incomeVal[] = {"< 1 LPA", "1 - 5 LPA", "5 - 10 LPA", "> 10 LPA"};
        income = new JComboBox<>(incomeVal);
        income.setBounds(400, 440, 200, 30);
        add(income);

        submit = new JButton("Submit");
        submit.setBounds(350, 520, 150, 35);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        String qualification = educationField.getText().trim();
        String occupation = occupationField.getText().trim();
        String aadhar = aadharField.getText().trim();
        String panNo = panField.getText().trim();
        String incomeValue = (String) income.getSelectedItem();

        String citizen = null;
        if (yes.isSelected()) citizen = "Yes";
        else if (no.isSelected()) citizen = "No";

        if (qualification.isEmpty() || occupation.isEmpty() || aadhar.isEmpty() ||
            panNo.isEmpty() || citizen == null) {

            JOptionPane.showMessageDialog(null, "All fields are mandatory");
            return;
        }

        try {
            Conn c = new Conn();
            String query =
                "INSERT INTO signuptwo(qualification, occupation, senior_citizen, aadhar, pan, income) " +
                "VALUES('" + qualification + "','" + occupation + "','" + citizen + "','" +
                aadhar + "','" + panNo + "','" + incomeValue + "')";

            c.s.executeUpdate(query);

            setVisible(false);
            new SignUpThree().setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SignUpTwo();
    }
}

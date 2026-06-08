package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import com.toedter.calendar.JDateChooser;
import java.util.*;

public class Signup extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12;
    JTextField t1, t2, t3, t4, t5, t6, t7;
    JRadioButton r1, r2, r3, r4, r5;
    JButton b;
    JDateChooser dateChooser;

    Random ran = new Random();
    long first4 = (ran.nextLong() % 9000L) + 1000L;
    String first = "" + Math.abs(first4);

    Signup() {

        setTitle("NEW ACCOUNT APPLICATION FORM");
        setLayout(null);

        // Logo
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("ASimulatorSystem/icons/logo.jpeg"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel logo = new JLabel(i3);
        logo.setBounds(20, 0, 100, 100);
        add(logo);

        // Heading
        l1 = new JLabel("APPLICATION FORM NO. " + first);
        l1.setFont(new Font("Raleway", Font.BOLD, 30));
        l1.setBounds(140, 20, 600, 40);
        add(l1);

        l2 = new JLabel("Page 1: Personal Details");
        l2.setFont(new Font("Raleway", Font.BOLD, 20));
        l2.setBounds(290, 80, 600, 30);
        add(l2);

        // Labels
        l3 = new JLabel("Name:");
        l4 = new JLabel("Father's Name:");
        l5 = new JLabel("Date of Birth:");
        l6 = new JLabel("Gender:");
        l7 = new JLabel("Email:");
        l8 = new JLabel("Marital Status:");
        l9 = new JLabel("Address:");
        l10 = new JLabel("City:");
        l11 = new JLabel("Pin Code:");
        l12 = new JLabel("State:");

        JLabel[] labels = {l3, l4, l5, l6, l7, l8, l9, l10, l11, l12};
        int y = 140;
        for (JLabel label : labels) {
            label.setFont(new Font("Raleway", Font.BOLD, 16));
            label.setBounds(100, y, 200, 30);
            add(label);
            y += 50;
        }

        // Text Fields - Corrected Positioning
        t1 = new JTextField(); // Name
        t1.setBounds(300, 140, 400, 30);
        add(t1);

        t2 = new JTextField(); // Father's Name
        t2.setBounds(300, 190, 400, 30);
        add(t2);

        // Date chooser (DOB) - Matches Label l5 (y=240)
        dateChooser = new JDateChooser();
        dateChooser.setBounds(300, 240, 400, 30);
        add(dateChooser);

        // Gender - Matches Label l6 (y=290)
        r1 = new JRadioButton("Male");
        r2 = new JRadioButton("Female");
        r1.setBounds(300, 290, 80, 30);
        r2.setBounds(400, 290, 100, 30);
        r1.setBackground(Color.WHITE);
        r2.setBackground(Color.WHITE);
        ButtonGroup bg1 = new ButtonGroup();
        bg1.add(r1); bg1.add(r2);
        add(r1); add(r2);

        t3 = new JTextField(); // Email - Matches Label l7 (y=340)
        t3.setBounds(300, 340, 400, 30);
        add(t3);

        // Marital Status - Matches Label l8 (y=390)
        r3 = new JRadioButton("Married");
        r4 = new JRadioButton("Unmarried");
        r5 = new JRadioButton("Other");
        r3.setBounds(300, 390, 100, 30);
        r4.setBounds(420, 390, 120, 30);
        r5.setBounds(560, 390, 100, 30);
        r3.setBackground(Color.WHITE);
        r4.setBackground(Color.WHITE);
        r5.setBackground(Color.WHITE);
        ButtonGroup bg2 = new ButtonGroup();
        bg2.add(r3); bg2.add(r4); bg2.add(r5);
        add(r3); add(r4); add(r5);

        t4 = new JTextField(); // Address - Matches Label l9 (y=440)
        t4.setBounds(300, 440, 400, 30);
        add(t4);

        t5 = new JTextField(); // City - Matches Label l10 (y=490)
        t5.setBounds(300, 490, 400, 30);
        add(t5);

        t6 = new JTextField(); // Pin Code - Matches Label l11 (y=540)
        t6.setBounds(300, 540, 400, 30);
        add(t6);

        t7 = new JTextField(); // State - Matches Label l12 (y=590)
        t7.setBounds(300, 590, 400, 30);
        add(t7);

        // Button
        b = new JButton("Next");
        b.setBounds(620, 660, 100, 30);
        b.setBackground(Color.BLACK);
        b.setForeground(Color.WHITE);
        b.addActionListener(this);
        add(b);

        getContentPane().setBackground(Color.WHITE);
        setSize(850, 800);
        setLocation(500, 120);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String formno = first;
        String name = t1.getText();
        String fname = t2.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();

        String gender = null;
        if (r1.isSelected()) gender = "Male";
        else if (r2.isSelected()) gender = "Female";

        String email = t3.getText();

        String marital = null;
        if (r3.isSelected()) marital = "Married";
        else if (r4.isSelected()) marital = "Unmarried";
        else if (r5.isSelected()) marital = "Other";

        String address = t4.getText();
        String city = t5.getText();
        String pincode = t6.getText();
        String state = t7.getText();

        try {
            if (name.equals("") || fname.equals("") || pincode.equals("")) {
                JOptionPane.showMessageDialog(null, "Fill all required fields");
            } else {
                Conn c1 = new Conn();
                String query = "insert into signup values('" + formno + "','" + name + "','" + fname + "','" + dob + "','" + gender + "','" + email + "','" + marital + "','" + address + "','" + city + "','" + pincode + "','" + state + "')";
                c1.s.executeUpdate(query);

                new Signup2(formno).setVisible(true);
                setVisible(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Signup();
    }
}
package ASimulatorSystem;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.util.*;

public class Signup3 extends JFrame implements ActionListener {

    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12;
    JRadioButton r1, r2, r3, r4;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton b1, b2;
    String formno;

    Signup3(String formno) {
        this.formno = formno;
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 3");
        setLayout(null);

        // Heading
        l1 = new JLabel("Page 3: Account Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));
        l1.setBounds(280, 40, 400, 40);
        add(l1);

        l2 = new JLabel("Account Type:");
        l2.setFont(new Font("Raleway", Font.BOLD, 18));
        l2.setBounds(100, 140, 200, 30);
        add(l2);

        r1 = new JRadioButton("Saving Account");
        r2 = new JRadioButton("Fixed Deposit Account");
        r3 = new JRadioButton("Current Account");
        r4 = new JRadioButton("Recurring Deposit Account");

        r1.setFont(new Font("Raleway", Font.BOLD, 16));
        r1.setBackground(Color.WHITE);
        r2.setFont(new Font("Raleway", Font.BOLD, 16));
        r2.setBackground(Color.WHITE);
        r3.setFont(new Font("Raleway", Font.BOLD, 16));
        r3.setBackground(Color.WHITE);
        r4.setFont(new Font("Raleway", Font.BOLD, 16));
        r4.setBackground(Color.WHITE);

        r1.setBounds(100, 180, 250, 30);
        r2.setBounds(350, 180, 300, 30);
        r3.setBounds(100, 220, 250, 30);
        r4.setBounds(350, 220, 300, 30);

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1); bg.add(r2); bg.add(r3); bg.add(r4);
        add(r1); add(r2); add(r3); add(r4);

        l3 = new JLabel("Card Number:");
        l3.setFont(new Font("Raleway", Font.BOLD, 18));
        l3.setBounds(100, 300, 200, 30);
        add(l3);

        l4 = new JLabel("XXXX-XXXX-XXXX-4184");
        l4.setFont(new Font("Raleway", Font.BOLD, 18));
        l4.setBounds(330, 300, 300, 30);
        add(l4);

        l5 = new JLabel("(Your 16-digit Card Number)");
        l5.setFont(new Font("Raleway", Font.BOLD, 12));
        l5.setBounds(100, 330, 200, 20);
        add(l5);

        l6 = new JLabel("PIN:");
        l6.setFont(new Font("Raleway", Font.BOLD, 18));
        l6.setBounds(100, 370, 200, 30);
        add(l6);

        l7 = new JLabel("XXXX");
        l7.setFont(new Font("Raleway", Font.BOLD, 18));
        l7.setBounds(330, 370, 300, 30);
        add(l7);

        l8 = new JLabel("Services Required:");
        l8.setFont(new Font("Raleway", Font.BOLD, 18));
        l8.setBounds(100, 450, 200, 30);
        add(l8);

        c1 = new JCheckBox("ATM CARD");
        c2 = new JCheckBox("Internet Banking");
        c3 = new JCheckBox("Mobile Banking");
        c4 = new JCheckBox("EMAIL Alerts");
        c5 = new JCheckBox("Cheque Book");
        c6 = new JCheckBox("E-Statement");

        JCheckBox[] boxes = {c1, c2, c3, c4, c5, c6};
        int cx = 100, cy = 500;
        for (int i = 0; i < boxes.length; i++) {
            boxes[i].setBackground(Color.WHITE);
            boxes[i].setFont(new Font("Raleway", Font.BOLD, 16));
            if (i % 2 == 0) {
                boxes[i].setBounds(100, cy, 200, 30);
            } else {
                boxes[i].setBounds(350, cy, 200, 30);
                cy += 40;
            }
            add(boxes[i]);
        }

        c7 = new JCheckBox("I hereby declare that the above details are correct to the best of my knowledge.");
        c7.setBackground(Color.WHITE);
        c7.setFont(new Font("Raleway", Font.BOLD, 12));
        c7.setBounds(100, 640, 600, 20);
        add(c7);

        b1 = new JButton("Submit");
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.setBounds(250, 700, 100, 30);
        b1.addActionListener(this);
        add(b1);

        b2 = new JButton("Cancel");
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.setBounds(420, 700, 100, 30);
        b2.addActionListener(this);
        add(b2);

        getContentPane().setBackground(Color.WHITE);
        setSize(850, 820);
        setLocation(350, 0);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b1) {
            String accountType = null;
            if (r1.isSelected()) accountType = "Saving Account";
            else if (r2.isSelected()) accountType = "Fixed Deposit Account";
            else if (r3.isSelected()) accountType = "Current Account";
            else if (r4.isSelected()) accountType = "Recurring Deposit Account";

            Random ran = new Random();
            long first7 = (ran.nextLong() % 90000000L) + 5040936000000000L;
            String cardno = "" + Math.abs(first7);
            
            long first3 = (ran.nextLong() % 9000L) + 1000L;
            String pin = "" + Math.abs(first3);

            String facility = "";
            if (c1.isSelected()) facility = facility + " ATM Card";
            if (c2.isSelected()) facility = facility + " Internet Banking";
            if (c3.isSelected()) facility = facility + " Mobile Banking";
            if (c4.isSelected()) facility = facility + " EMAIL Alerts";
            if (c5.isSelected()) facility = facility + " Cheque Book";
            if (c6.isSelected()) facility = facility + " E-Statement";

            try {
                if (accountType == null || !c7.isSelected()) {
                    JOptionPane.showMessageDialog(null, "Fill all fields and accept declaration");
                } else {
                    Conn c = new Conn();
                    String q1 = "insert into signupthree values('"+formno+"','"+accountType+"','"+cardno+"','"+pin+"','"+facility+"')";
                    String q2 = "insert into login values('"+formno+"','"+cardno+"','"+pin+"')";
                    
                    c.s.executeUpdate(q1);
                    c.s.executeUpdate(q2);
                    
                    JOptionPane.showMessageDialog(null, "Card Number: " + cardno + "\n Pin: " + pin);
                    
                    new Deposit(pin).setVisible(true);
                    setVisible(false);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == b2) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new Signup3("");
    }
}
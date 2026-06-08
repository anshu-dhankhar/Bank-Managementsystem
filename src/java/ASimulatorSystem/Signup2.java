package ASimulatorSystem;

import ASimulatorSystem.icons.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Signup2 extends JFrame implements ActionListener {
    
    JLabel l1, l2, l3, l4, l5, l6;
    JButton b;
    JComboBox<String> c1, c2, c3;
    String formno;

    Signup2(String formno) {
        this.formno = formno;
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
        setLayout(null);

        l1 = new JLabel("Page 2: Additional Details");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));
        l1.setBounds(280, 30, 600, 40);
        add(l1);

        l2 = new JLabel("Religion:");
        l2.setFont(new Font("Raleway", Font.BOLD, 18));
        l2.setBounds(100, 120, 100, 30);
        add(l2);

        String religion[] = {"Hindu", "Muslim", "Sikh", "Christian", "Other"};
        c1 = new JComboBox<>(religion);
        c1.setBackground(Color.WHITE);
        c1.setBounds(350, 120, 320, 30);
        add(c1);

        l3 = new JLabel("Category:");
        l3.setFont(new Font("Raleway", Font.BOLD, 18));
        l3.setBounds(100, 170, 100, 30);
        add(l3);

        String category[] = {"General", "OBC", "SC", "ST", "Other"};
        c2 = new JComboBox<>(category);
        c2.setBackground(Color.WHITE);
        c2.setBounds(350, 170, 320, 30);
        add(c2);

        b = new JButton("Next");
        b.setFont(new Font("Raleway", Font.BOLD, 14));
        b.setBackground(Color.BLACK);
        b.setForeground(Color.WHITE);
        b.setBounds(570, 640, 100, 30);
        b.addActionListener(this);
        add(b);

        getContentPane().setBackground(Color.WHITE);
        setSize(850, 750);
        setLocation(500, 120);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String sreligion = (String)c1.getSelectedItem();
        String scategory = (String)c2.getSelectedItem();
        
        try {
            // 1. Connect and Save Page 2 data to the database
            Conn c = new Conn();
            String query = "insert into signuptwo values('"+formno+"','"+sreligion+"','"+scategory+"')";
            c.s.executeUpdate(query);
            
            
            // 3. Open Signup3 and close this window
            new Signup3(formno).setVisible(true);
            setVisible(false);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        }

    public static void main(String[] args) {
        new Signup2("").setVisible(true);
    }
}

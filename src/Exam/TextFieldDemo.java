package Exam;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class TextFieldDemo {
    public static void main(String[] args) throws Exception{
        JFrame f = new JFrame("Form");
        f.setLayout(new FlowLayout());

        JLabel l = new JLabel("Enter Name :");
        f.add(l);

        JTextField t = new JTextField(30);
        f.add(t);


        JLabel l2 = new JLabel("Gender :");
        f.add(l2);

        JRadioButton r1 = new JRadioButton("Male");
        JRadioButton r2 = new JRadioButton("Female");

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);

        f.add(r1);
        f.add(r2);

        JButton b = new JButton("Submit");
        f.add(b);

        JTextArea ta = new JTextArea();
        f.add(ta);

        b.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = t.getText();
                String gender = r1.isSelected() ? "Male" : r2.isSelected() ? "Female" : "Others";
                ta.setText("Name :" + name + "\n Gender :"+gender);
            }
        });


        f.setSize(500,500);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}

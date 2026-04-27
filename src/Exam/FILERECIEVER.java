package Exam;

import java.awt.event.*;
import java.net.*;
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.Scanner;


public class FILERECIEVER {
    public static void main(String[] args) throws Exception{

        Socket s = new Socket("localhost",333);

        PrintWriter out = new PrintWriter(s.getOutputStream(),true);

        JFrame f = new JFrame("File-Transfer");
        f.setLayout(new FlowLayout());
        f.setVisible(true);
        f.setSize(300,300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JLabel l = new JLabel("Enter Path");
        f.add(l);
        JTextField t = new JTextField(100);
        f.add(t);
        JButton b = new JButton("SUBMIT");
        f.add(b);

        b.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                String path = t.getText();
                out.println(path);
            }
        });

        BufferedInputStream bis = new BufferedInputStream(s.getInputStream());
        File download = new File("download.pdf");
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(download));

        byte[] buffer = new byte[4096];
        int bytesRead;
        while((bytesRead = bis.read(buffer))!=-1){
            bos.write(buffer,0,bytesRead);
        }
        bos.flush();

        bos.close();
        bis.close();
        out.close();
        s.close();
    }
}

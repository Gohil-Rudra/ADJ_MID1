package Exam;

import java.util.*;
import java.net.*;
import java.io.*;

public class SERVER2 {
    public static void main(String[] args) throws Exception{

        Socket s = new Socket("localhost",888);


        Scanner sc = new Scanner(System.in);
        PrintWriter out = new PrintWriter(s.getOutputStream(),true);

        System.out.print("Enter Number :");
        out.println(sc.nextLine());

        BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
        System.out.println(br.readLine());
    }
}

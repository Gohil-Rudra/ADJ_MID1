package Exam;

import java.net.*;
import java.io.*;
import java.util.*;

public class CLIENT1 {
    public static void main(String[] args) throws Exception{
        ServerSocket s = new ServerSocket(333);
        Socket client = s.accept();

        System.out.println("Connection est...");

        BufferedReader br = new BufferedReader(new InputStreamReader(client.getInputStream()));
        PrintWriter out = new PrintWriter(client.getOutputStream(),true);
        Scanner sc = new Scanner(System.in);
        while(true){
            String msg = br.readLine();
            if ((msg == null || msg.equalsIgnoreCase("exit"))){
                break;
            }
            System.out.println("Client :" + msg);
            System.out.print("Server :");
            out.println(sc.nextLine());
        }
    }

}

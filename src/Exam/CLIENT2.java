package Exam;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class CLIENT2 {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 333);


        BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Client :");
            out.println(sc.nextLine());

            String msg;
            if ((msg = br.readLine()) == null) {
                break;
            }
            System.out.println("Server :" + msg);

        }
    }
}

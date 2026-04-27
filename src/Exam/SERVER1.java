package Exam;

import java.util.*;
import java.net.*;
import java.io.*;
import java.math.*;

public class SERVER1 {

    static boolean IsArmStrong(int num,int len){
        int temp = num;
        int sum = 0;
        while(temp > 0){
            sum += (int) Math.pow(temp % 10,len);
            temp /= 10;
        }
        if (sum == num) return true;
        return false;
    }

    public static void main(String[] args) throws Exception{

        ServerSocket s = new ServerSocket(888);
        Socket client = s.accept();
        // connection est

        // set Reading
        BufferedReader br = new BufferedReader(new InputStreamReader(client.getInputStream()));
        String num = br.readLine();
        int l = num.length();
        int n = Integer.parseInt(num);

        // set Writing here it is from keyboard so
        PrintWriter out = new PrintWriter(client.getOutputStream(),true);
        out.println(IsArmStrong(n,l) ? "Yup it is !" : "No its not...");
    }
}

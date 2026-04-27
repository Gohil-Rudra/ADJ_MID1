package Exam;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class FILESENDER {
    public static void main(String[] args) throws Exception{

        ServerSocket s = new ServerSocket(333);
        Socket client = s.accept();
        System.out.println("Connection Est");

        BufferedReader br = new BufferedReader(new InputStreamReader(client.getInputStream()));
        String f = br.readLine();
        try{
            File file = new File(f);

            BufferedInputStream bis = new BufferedInputStream(new FileInputStream(f));

            BufferedOutputStream bos = new BufferedOutputStream(client.getOutputStream());

            byte[] buffer = new byte[4096];
            int bytesRead;
            while((bytesRead = bis.read(buffer)) != -1){
                bos.write(buffer,0,bytesRead);
            }
            bos.flush();
            bos.close();
            bis.close();

        } catch (Exception e) {
            System.out.println("File not Found");
        }

        br.close();
        client.close();
        s.close();
    }
}

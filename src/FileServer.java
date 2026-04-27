import java.net.*;
import java.io.*;
import java.util.*;

public class FileServer {
    public static void main(String[] args) throws Exception{
        ServerSocket s = new ServerSocket(888);
        Socket client = s.accept();
        System.out.println("Connection Established...");

        BufferedReader br = new BufferedReader(new InputStreamReader(client.getInputStream()));
        String filename = br.readLine();

        File file = new File(filename);

        if (!file.exists()){
            client.close();
            return;
        }

        BufferedInputStream bis = new BufferedInputStream(new FileInputStream(file)); // so read from here

        BufferedOutputStream bos = new BufferedOutputStream(client.getOutputStream()); // paste here

        byte[] buffer = new byte[4096];
        int bytesRead;

        while((bytesRead = bis.read(buffer))!= -1){
            bos.write(buffer,0,bytesRead);
        }
        bos.flush();


        bos.close();
        bis.close();
        br.close();
        client.close();
        s.close();

        System.out.println("File sended...");
    }
}

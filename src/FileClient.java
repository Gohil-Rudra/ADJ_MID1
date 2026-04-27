import java.net.*;
import java.io.*;
import java.util.*;

public class FileClient {
    public static void main(String[] args) throws Exception{
        Socket s = new Socket("localhost",888);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter File name :");
        String file = sc.nextLine();


        PrintWriter out = new PrintWriter(s.getOutputStream());
        out.println(file);
        out.flush();

        BufferedInputStream bis = new BufferedInputStream(s.getInputStream());
        File f = new File(file);
        BufferedOutputStream download = new BufferedOutputStream(new FileOutputStream("sample.txt"));

        byte[] buffer = new byte[4096];
        int bytesRead;

        boolean flag = false;
        while((bytesRead = bis.read(buffer)) != -1){
            download.write(buffer,0,bytesRead);
            flag = true;
        }
        download.flush();

        if (flag){
            System.out.println("Done !");
        }
        else{
            System.out.println("File not Found");
        }
        download.close();
        bis.close();
        out.close();

    }
}

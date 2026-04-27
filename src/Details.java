import java.io.*;
import java.net.*;
import java.util.*;

public class Details {
    public static void main(String[] args) throws Exception{
        URL obj = new URL("https://www.google.com");
        URLConnection con = obj.openConnection();

        System.out.println("Date : " + new Date(con.getDate()));
        System.out.println("Content-type :" + con.getContentType());
        System.out.println("Expiry :" + con.getExpiration());
        System.out.println("Last Modified :" + new Date(con.getLastModified()));
        int l = con.getContentLength();
        if (l==0){
            System.out.println("Content Not Available");
            return;
        }
        else{
            BufferedInputStream bis = new BufferedInputStream(con.getInputStream());
            File f = new File("details.html");
            BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(f));

            byte[] buffer = new byte[4096];
            int bytesRead;
            while((bytesRead = bis.read(buffer)) != -1){
                bos.write(buffer,0,bytesRead);
                bos.flush();
            }
        }
    }
}

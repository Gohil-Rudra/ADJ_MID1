import java.io.*;
import java.net.*;
import java.util.*;


// it will act as a Client
public class Server2 {
    public static void main(String[] args) throws Exception{

        Socket s = new Socket("localhost",777);
        Scanner sc = new Scanner(System.in);

        BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));

        PrintWriter pw = new PrintWriter(s.getOutputStream(),true);

        while(true){

            System.out.print("Client :");
            String client_msg = sc.nextLine();
            pw.println(client_msg);

            if (client_msg.equalsIgnoreCase("exit")){
                break;
            }

            String server_msg =  br.readLine();
            if (server_msg == null) break;
            System.out.println("Server :" + server_msg);
        }

        pw.close();
        br.close();
        s.close();
    }
}

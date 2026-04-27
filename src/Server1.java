import java.io.*;
import java.net.*;
import java.util.*;


// it will act as a server
public class Server1 {
    public static void main(String[] args) throws Exception{

        ServerSocket server = new ServerSocket(777);
        System.out.println("Server Waiting for Client...");

        Socket client = server.accept();
        System.out.println("Client connected...");

        Scanner sc = new Scanner(System.in);

        BufferedReader br = new BufferedReader(new InputStreamReader(client.getInputStream()));
        PrintWriter pw = new PrintWriter(client.getOutputStream(),true);

        while(true){
            // Read Msg

            String client_msg = br.readLine();
            
            if (client_msg == null || client_msg.equalsIgnoreCase("exit")){
                break;
            }
            System.out.println("Client :" + client_msg);

            // Write Msg
            System.out.print("Server :");
            String msg = sc.nextLine();
            pw.println(msg);
        }

        pw.close();
        br.close();
        client.close();
        server.close();
    }
}


// Text → PrintWriter / BufferedReader
//Binary → BufferedInputStream / BufferedOutputStream
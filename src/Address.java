import java.util.*;
import java.net.*;

public class Address {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Address :");
        String site = sc.nextLine();

        InetAddress ip = InetAddress.getByName(site);
        System.out.println("Ip address of " + site +" :" + ip);
    }
}



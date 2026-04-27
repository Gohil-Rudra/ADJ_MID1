import java.util.*;
import java.sql.*;
import java.net.*;

public class Transaction {
    public static void main(String[] args) throws Exception{

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","rudra");
        con.setAutoCommit(false);

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter source Id :");
        int a = sc.nextInt();
        System.out.println("Enter Dest Id :");
        int b = sc.nextInt();

        PreparedStatement ps = con.prepareStatement("UPDATE TRANS SET Amt = Amt + ? WHERE Id = ?");

        // 1 gives to 2
        ps.setInt(1,500);
        ps.setInt(2,b);

        int flag1 = ps.executeUpdate();

        ps.setInt(1,-500);
        ps.setInt(2,a);

        int flag2 = ps.executeUpdate();

        if (flag1 == 1 && flag2 == 1){
            con.commit();
            System.out.println("Successfully Done");
        }
        else{
            con.rollback();
            System.out.println("Error occured try again later");
        }

        con.close();
    }
}

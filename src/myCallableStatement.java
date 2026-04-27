import java.sql.*;

public class myCallableStatement {
    public static void main(String[] args) throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","rudra");

        CallableStatement cs = conn.prepareCall("{CALL INSERT_STUDENT(?,?,?)}");

        cs.setInt(1,1);
        cs.setString(2,"Bapu");
        cs.setString(3,"WHO KNOWS");
        cs.executeUpdate();

        cs.close();
        conn.close();
    }
}

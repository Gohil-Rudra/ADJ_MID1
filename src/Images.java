import java.sql.*;
import java.io.*;
public class Images {
    public static void main(String[] args) throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","rudra");


        File f = new File("C://Users//rudra//OneDrive//Desktop//grant.png");
        BufferedInputStream fis = new BufferedInputStream(new FileInputStream(f));

        String query = "INSERT INTO IMAGES(id,name,image) VALUES (?,?,?);";
        PreparedStatement ps = conn.prepareStatement(query);

        ps.setInt(1,1);
        ps.setString(2,"Grant");
        ps.setBinaryStream(3,fis,(int)f.length());

        ps.executeUpdate();
    }
}

import java.io.*;
import java.sql.*;

public class TextFile {
    public static void main(String[] args) throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql//localhost:3306/mydb","root","rudra");

        PreparedStatement ps = con.prepareStatement("INSERT INTO FILES(id,file) VALUES (?,?)");

        File file = new File("C://Users//rudra//OneDrive//Desktop//abc.txt");

        // to read file
        BufferedInputStream bis =  new BufferedInputStream(new FileInputStream(file));

        // to write file
        ps.setInt(1,1);
        ps.setBinaryStream(2,bis,(int)file.length());
        ps.executeUpdate();
    }
}


//Class.forName("com.mysql.cj.jdbc.Driver");
//        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","rudra");
//
//
//        File f = new File("C://Users//rudra//OneDrive//Desktop//abc.txt");
//        BufferedInputStream fis = new BufferedInputStream(new FileInputStream(f));
//
//        String query = "INSERT INTO FILES(id,file) VALUES (?,?);";
//        PreparedStatement ps = conn.prepareStatement(query);
//
//        ps.setInt(1,1);
//        ps.setBinaryStream(2,fis,(int)f.length());
//
//        ps.executeUpdate();
import java.io.*;
import java.sql.*;

public class SeeFile {
    public static void main(String[] args) throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","rudra");

        String query = "SELECT file FROM FILES WHERE id = ?;";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setInt(1,1);
        ResultSet rs= ps.executeQuery();

        if (rs.next()) {
            File f = new File("abc.txt");
            BufferedInputStream bis = new BufferedInputStream(rs.getBinaryStream("file"));
            BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(f));

            byte[] buffer = new byte[4096]; // 4kb = 4
            int bytesRead;
            while ((bytesRead = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, bytesRead);
            }
            bos.close();
            bis.close();
        }
        rs.close();
        ps.close();
        conn.close();
    }
}

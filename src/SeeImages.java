import java.sql.*;
import java.io.*;

public class SeeImages {
    public static void main(String[] args) throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","rudra");

        String query = "SELECT image FROM IMAGES WHERE ID = ?;";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setInt(1,1);
        ResultSet rs = ps.executeQuery();

        // input stream is for reading
        // output stream is for writing
        // same is for FileInputStream and FileOutputStream

        if (rs.next()){

            File file = new File("grant.png");

            BufferedInputStream bis = new BufferedInputStream(rs.getBinaryStream("image"));
            BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(file));


            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = bis.read(buffer)) != -1){
                bos.write(buffer,0,bytesRead);
            }
            bis.close();
            bos.flush();
            rs.close();
            ps.close();
            conn.close();
        }
    }
}

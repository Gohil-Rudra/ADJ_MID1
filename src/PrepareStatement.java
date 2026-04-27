import java.sql.*;
import java.util.Scanner;

public class PrepareStatement {
    public static void main(String[] args) throws Exception{
        String url = "jdbc:mysql://localhost:3306/mydb";
        String user = "root";
        String password = "rudra";

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection(url,user,password);

        // let's get metadata baby
        Statement s = conn.createStatement();
        ResultSet rs = s.executeQuery("SELECT * FROM DEMOTB LIMIT 1;");
        ResultSetMetaData meta = rs.getMetaData();
        int columnCount = meta.getColumnCount();


        StringBuilder columns = new StringBuilder();
        StringBuilder placeholder = new StringBuilder();

        for(int i=1;i<=columnCount;i++){
            columns.append(meta.getColumnName(i));
            placeholder.append("?");
            if (i != columnCount){
                columns.append(",");
                placeholder.append(",");
            }
        }


        String query = "INSERT INTO DEMOTB(" + columns + ") VALUES (" + placeholder+ ");";
        PreparedStatement ps = conn.prepareStatement(query); // note its Prepare"d" Statement

        Scanner sc = new Scanner(System.in);
        for(int i=1;i<=columnCount;i++) {
            System.out.println("Enter " + meta.getColumnName(i) + " :");
            String value = sc.nextLine();
            ps.setString(i, value);
        }
        int rowsUpdated = ps.executeUpdate();
        System.out.println("row(s) updated :"+rowsUpdated);
    }
}

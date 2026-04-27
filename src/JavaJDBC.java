import java.sql.*;

public class JavaJDBC {
    public static void main(String[] args) throws Exception{

        String url = "jdbc:mysql://localhost:3306/mydb";
        String user = "root";
        String password = "rudra";

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection conn = DriverManager.getConnection(url,user,password);

        Statement s = conn.createStatement();

        s.execute("CREATE TABLE DemoTB(Id INT,Name VARCHAR(50),Dept VARCHAR(30));");
        s.execute("INSERT INTO DemoTB VALUES (1,'rudra','IT');");

        ResultSet rs = s.executeQuery("SELECT * FROM DemoTB;");

        ResultSetMetaData meta = rs.getMetaData();
        int columnCount = meta.getColumnCount();

        while (rs.next()){
            for (int i=1;i<=columnCount;i++){
                System.out.print(meta.getColumnName(i)+" : " + rs.getString(i) + "  ");
            }
            System.out.println();
        }
        s.close();
        conn.close();
    }
}

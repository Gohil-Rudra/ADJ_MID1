package Exam;

import java.sql.*;
import java.util.*;

public class PREPARE {
    public static void main(String[] args) throws Exception{

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","rudra");


//        // Get MetaData
          Statement s = conn.createStatement();
//        s.execute("CREATE TABLE EXAM(ID INT , NAME VARCHAR(50) , AGE INT);");

        ResultSet rs = s.executeQuery("SELECT * FROM EXAM LIMIT 1");
        ResultSetMetaData meta = rs.getMetaData();
        int ColumnCount = meta.getColumnCount();


        StringBuilder columns = new StringBuilder();
        StringBuilder placehoder = new StringBuilder();

        for(int i=1;i<=ColumnCount;i++){
            columns.append(meta.getColumnName(i));
            placehoder.append("?");
            if (i != ColumnCount){
                columns.append(',');
                placehoder.append(',');
            }
        }

        String Query = "INSERT INTO EXAM ( "+columns+" ) VALUES ( "+placehoder+" );";
        PreparedStatement ps = conn.prepareStatement(Query);

        Scanner sc = new Scanner(System.in);
        for (int i=0;i<3;i++){
            for(int j=1;j<=ColumnCount;j++){
                System.out.println("Enter " + meta.getColumnName(j) + ":");
                ps.setString(j,sc.nextLine());
            }
            ps.addBatch();
        }

        int[] rowsUpdate = ps.executeBatch();
        System.out.println("row(s) affected : "+ rowsUpdate);
    }
}

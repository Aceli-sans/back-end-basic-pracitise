package mydb;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class TestDb {
    public static void main(String[] args) {
        //数据库连接
        String url = "jdbc:mysql://localhost:3306/lin_002?useSSL=false&useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";
        String user="root";
        String pass="wang1014jing";
        try{
            Connection conn = DriverManager.getConnection(url, user, pass);
            //System.out.println(conn);
            //sql
            Statement stmt = conn.createStatement();
            String sql_1 = "SELECT * FROM tab_teacher";
            String sql_2 = "SELECT * FROM tab_student";
            //查询executeQuery select
            ResultSet rs_1 = stmt.executeQuery(sql_1);

            //处理结果集
            while(rs_1.next()) {
                int id = rs_1.getInt("id");
                String name = rs_1.getString("name");
                String password = rs_1.getString("password");
                double score = rs_1.getDouble("score");
                System.out.println("id: " + id + ", name: " + name + ", password: " + password + ", score: " + score);
            }
            //关闭结果集
            rs_1.close();
            ResultSet rs_2 = stmt.executeQuery(sql_2);
            while(rs_2.next()){
                int id = rs_2.getInt("sid");
                String name = rs_2.getString("sname");
                String gender = rs_2.getString("gender");
                double score = rs_2.getDouble("score");
                System.out.println("id: " + id + ", name: " + name + ", gender: " + gender + ", score: " + score);
            }
            rs_2.close();
            stmt.close();
            conn.close();
            System.out.println("数据库连接关闭");

        } catch(SQLException e){
            e.printStackTrace();
        }
    }
}

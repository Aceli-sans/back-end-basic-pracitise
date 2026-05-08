package mydb;
import java.sql.*;

public class TestDb2 {
    public static void main(String[] args) {
        //数据库连接
        String url = "jdbc:mysql://localhost:3306/lin_002?useSSL=false&useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";
        String user="root";
        String pass="wang1014jing";
        try{
            Connection conn = DriverManager.getConnection(url, user, pass);
            //System.out.println(conn);
            //sql
            String name1="张三";
            String pass1="123456";
            double score1=85.5;
            String sql="insert into tab_teacher (id,name,password,score) values(null,?,?,?)";

            //预编译sql
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1,name1);
            stmt.setString(2,pass1);
            stmt.setDouble(3,10000);
            //查询executeUpdate insert delete update
            //Statement stmt = conn.createStatement();
            int row=stmt.executeUpdate();
            if(row>0){
                System.out.println("数据插入成功");
            }else{
                System.out.println("数据插入失败");
            }
            //关闭资源
            stmt.close();
            conn.close();
            System.out.println("数据库连接关闭");

        } catch(SQLException e){
            e.printStackTrace();
        }
    }
}

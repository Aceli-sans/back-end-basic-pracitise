package mysys.util;

import org.apache.commons.dbcp.BasicDataSource;
import org.apache.commons.dbcp.BasicDataSourceFactory;

import java.sql.*;
import java.util.Properties;

public class JdbcUtil {
    //    private static String url = "jdbc:mysql://localhost:3306/lin_002?useSSL=false&useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";
//    private static String user="root";
//    private static String pass="wang1014jing";
    private static BasicDataSource dataSource;
    static {
        Properties prop = new Properties();
        try{

            prop.load(JdbcUtil.class.getClassLoader().getResourceAsStream("db.properties"));
            dataSource =(BasicDataSource) BasicDataSourceFactory.createDataSource(prop);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public static Connection getConnection() {
        try{
            Connection conn=dataSource.getConnection();
            return conn;
        } catch(SQLException e){
            e.printStackTrace();
            return null;
        }

    }
    public static void close(ResultSet rs, Statement stmt, Connection conn) {
        try{
            if(rs!=null){
                rs.close();
            }
            if(stmt!=null){
                stmt.close();
            }
            if(conn!=null){
                conn.close();
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public static void close( Statement stmt, Connection conn) {
        try{
            if(stmt!=null){
                stmt.close();
            }
            if(conn!=null){
                conn.close();
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}

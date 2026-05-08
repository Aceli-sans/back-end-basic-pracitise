package mysys.dao.impl;

import mysys.mapper.RomMapper;
import mysys.util.JdbcUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

//抽象类负责实例化
public abstract class JDBCTemplate {
    //增删改
    public boolean executeUpdate(final String SQL,Object... params){
        Connection con = JdbcUtil.getConnection();
        //执行sql语句
        try{
            PreparedStatement pst = con.prepareStatement(SQL);
            setParams(params, pst);
            int row=pst.executeUpdate();
            JdbcUtil.close(pst, con);
            return row>0;
        }catch(SQLException e){
            e.printStackTrace();

        }
        return false;
    }

    private void setParams(Object[] params, PreparedStatement pst) {
        try {
            if (params != null && params.length > 0) {
                for (int i = 0; i < params.length; i++) {
                    pst.setObject(i + 1, params[i]);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    //查询多条记录
    public <T> List<T> queryAll(final String SQL, RomMapper<T> romMapper,Object... params){
        List<T> list = new ArrayList<T>();
        Connection con = JdbcUtil.getConnection();
        try{
            PreparedStatement pst=con.prepareStatement(SQL);
            setParams(params, pst);
            ResultSet rs=pst.executeQuery();
            while(rs.next()){
                //将mysql的记录映射为Java的一个类
                T entity= romMapper.mapper(rs);
                //System.out.println(entity);
                //将对象存入集合中
                list.add(entity);
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    //查询一条记录
    public <T> T queryOne(final String SQL, RomMapper<T> romMapper,Object... params){
        Connection con = JdbcUtil.getConnection();
        try{
            PreparedStatement pst=con.prepareStatement(SQL);
            setParams(params, pst);
            ResultSet rs=pst.executeQuery();
            if(rs.next()){
                //将mysql的记录映射为Java的一个类
                T entity= romMapper.mapper(rs);
                return entity;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}

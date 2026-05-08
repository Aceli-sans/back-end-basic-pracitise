package mysys.dao.impl;

import mysys.dao.TeacherDAO;
import mysys.entity.Teacher;
import mysys.mapper.TeacherMapper;
import mysys.util.JdbcUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TeacherDAOImpl extends JDBCTemplate implements TeacherDAO {

    @Override
    public Teacher login(String name, String pwd) {
        return null;
    }

    @Override
    public boolean getName(String name) {
        String sql="select * from tab_teacher where name=?";
        Object obj[]={name};
        return this.queryOne(sql, new TeacherMapper(), obj)!=null;
    }

    @Override
    public boolean getId(int id) {
        String sql="select * from tab_teacher where id=?";
        Object obj[]={id};
        //return !this.queryAll(sql, new TeacherMapper(), obj).isEmpty();
        return this.queryOne(sql, new TeacherMapper(), obj)!=null;
    }

    @Override
    public List<Teacher> selectALL() {
        String sql="select * from tab_teacher";
        return this.queryAll(sql, new TeacherMapper());
    }

    @Override
    public Teacher selectById(int id) {
        String sql="select * from tab_teacher where id=?";
        Object obj[]={id};
        //return this.queryAll(sql, new TeacherMapper(), obj).get(0);
        return this.queryOne(sql, new TeacherMapper(), obj);
    }

    @Override
    public Teacher selectByName(String name) {
        String sql="select * from tab_teacher where name=?";
        Object obj[]={name};
        //return this.queryAll(sql, new TeacherMapper(), obj).get(0);
        return this.queryOne(sql, new TeacherMapper(), obj);
    }

    @Override
    public boolean add(Teacher teacher) {
        String sql="insert into tab_teacher (id,name,password,score) values(null,?,?,?)";
        Object obj[]={teacher.getName(),teacher.getPass(),teacher.getScore()};
        return this.executeUpdate(sql, obj);
    }

    @Override
    public boolean del(int id) {
        String sql="delete from tab_teacher where id=?";
        Object obj[]={id};
        return this.executeUpdate(sql, obj);
    }

    @Override
    public boolean upd(Teacher teacher) {
        String sql = "update tab_teacher set name=?,password=? where id=?";
        Object obj[] = {teacher.getName(), teacher.getPass(), teacher.getId()};
        return this.executeUpdate(sql, obj);
    }
}

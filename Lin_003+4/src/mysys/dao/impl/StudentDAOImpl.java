package mysys.dao.impl;

import mysys.dao.StudentDAO;
import mysys.entity.Student;
import mysys.entity.Teacher;
import mysys.mapper.RomMapper;
import mysys.mapper.StudentMapper;
import mysys.util.JdbcUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAOImpl extends JDBCTemplate implements StudentDAO {

    @Override
    public List<Student> selectALL() {
        String sql="select * from tab_student";
        return this.queryAll(sql, new StudentMapper());
    }

    @Override
    public Student selectById(int id) {
        String sql="select * from tab_student where sid=?";
        Object obj[]={id};
        //return this.queryAll(sql, new StudentMapper(), obj).get(0);
        return this.queryOne(sql, new StudentMapper(), obj);
    }


    @Override
    public Student selectByName(String name) {
        String sql="select * from tab_student where sname=?";
        Object obj[]={name};
        //return this.queryAll(sql, new StudentMapper(), obj).get(0);
        return this.queryOne(sql, new StudentMapper(), obj);
    }

    @Override
    public boolean add(Student student) {
        String sql="insert into tab_student (sid,sname,score,gender) values(null,?,?,?)";
        Object obj[]={student.getSname(),student.getScore(),student.getGender()};
        return this.executeUpdate(sql, obj);
    }

    @Override
    public boolean del(int id) {
        String sql="delete from tab_student where sid=?";
        Object obj[]={id};
        return this.executeUpdate(sql,obj);
    }

    @Override
    public boolean upd(Student student) {
        String sql="update tab_student set sname=?,score=?,gender=?  where sid=?";
        Object obj[] = {student.getSname(), student.getScore(), student.getSid()};
        return this.executeUpdate(sql, obj);
    }

    @Override
    public List<Student> selectByGender(String gender) {
        String sql="select * from tab_student where gender=?";
        Object obj[]={gender};
        return this.queryAll(sql, new StudentMapper(), obj);
    }

    @Override
    public boolean getName(String name) {
        String sql="select * from tab_student where sname=?";
        Object obj[]={name};
        //return !this.queryAll(sql, new StudentMapper(), obj).isEmpty();
        return  this.queryOne(sql, new StudentMapper(), obj)!=null;
    }
}

package mysys.mapper;

import mysys.entity.Student;

import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentMapper implements RomMapper<Student>{

    @Override
    public Student mapper(ResultSet rst){
        Student student = new Student();
        try{
            student.setSid( rst.getInt("sid"));
            student.setSname( rst.getString("sname"));
            student.setScore( rst.getDouble("score"));
            student.setGender( rst.getString("gender"));
            return student;
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
}

package mysys.mapper;

import mysys.entity.Teacher;

import java.sql.ResultSet;

public class TeacherMapper implements RomMapper<Teacher>{

    @Override
    public Teacher mapper(ResultSet rst){
        Teacher teacher = new Teacher();
        try{
            teacher.setId(rst.getInt("id"));
            teacher.setName(rst.getString("name"));
            teacher.setPass(rst.getString("password"));
            teacher.setScore(rst.getDouble("score"));
            return teacher;
        }catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
}

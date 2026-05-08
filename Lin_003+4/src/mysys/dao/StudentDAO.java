package mysys.dao;

import mysys.entity.Student;
import java.util.List;

public interface StudentDAO extends BaseDAO<Student>{
    //根据性别查询学生
    List<Student> selectByGender(String gender);
    boolean getName(String name);
}

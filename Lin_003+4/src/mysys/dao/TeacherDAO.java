package mysys.dao;

import mysys.entity.Teacher;

import java.util.List;
public interface TeacherDAO extends BaseDAO<Teacher> {
    Teacher login(String name,String pwd);
    boolean getName(String name);
    boolean getId(int id);

}

package mysys.service;

import mysys.entity.Teacher;

import java.util.List;

public interface TeacherService {
    // methods
    // query all teachers
    List<Teacher> queryAll();
    // query by id
    Teacher queryById(int id);
    // query by name
    Teacher queryByName(String name);
    // add a teacher
    String addTeacher(Teacher teacher);
    // delete a teacher
    String deleteTeacher(int id1);
    // update a teacher
    String updateTeacher(Teacher teacher2);
}

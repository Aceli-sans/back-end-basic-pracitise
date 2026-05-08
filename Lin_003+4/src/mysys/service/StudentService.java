package mysys.service;

import mysys.entity.Student;

import java.util.List;

public interface StudentService {

    List<Student> QueryAll();

    Student QueryBySid(int sid);

    Student QueryBySname(String sname);

    String addStudent(Student student);

    String deleteStudent(int sid);

    String updateStudent(Student student);

}

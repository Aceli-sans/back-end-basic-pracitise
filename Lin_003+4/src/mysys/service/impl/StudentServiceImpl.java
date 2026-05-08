package mysys.service.impl;

import mysys.dao.StudentDAO;
import mysys.dao.impl.StudentDAOImpl;
import mysys.entity.Student;
import mysys.factory.BeanFactory;
import mysys.service.StudentService;

import java.sql.SQLException;
import java.util.List;

public class StudentServiceImpl implements StudentService {
    //private StudentDAO studentDAO=new StudentDAOImpl();
    private StudentDAO studentDAO= (StudentDAO) BeanFactory.getBean("StudentDAO");
    @Override
    public List<Student> QueryAll() {
        return studentDAO.selectALL();
    }

    @Override
    public Student QueryBySid(int sid) {
        return studentDAO.selectById(sid);
    }

    @Override
    public Student QueryBySname(String sname) {
        return studentDAO.selectByName(sname);
    }

    @Override
    public String addStudent(Student student) {
        boolean flag=studentDAO.getName(student.getSname());
        if(flag){
            return "用户名已存在";
        }else{
            boolean add=studentDAO.add(student);
            if(add) {
                return "添加用户成功";
            }
        }
        return "添加用户失败";
    }

    @Override
    public String deleteStudent(int sid) {
        boolean flsg=studentDAO.del(sid);
        if(flsg){
            return "删除学生成功";
        }else{
            return "删除学生失败";
        }
    }

    @Override
    public String updateStudent(Student student) {
        boolean flag=studentDAO.upd(student);
        if(flag){
            return "修改学生成功";
        }else{
            return "修改学生失败";
        }
    }
}

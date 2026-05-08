package mysys.service.impl;

import mysys.dao.TeacherDAO;
import mysys.dao.impl.TeacherDAOImpl;
import mysys.entity.Teacher;
import mysys.factory.BeanFactory;
import mysys.service.TeacherService;

import java.util.List;

public class TeacherServiceImpl implements TeacherService {
    //private TeacherDAO teacherDao = new TeacherDAOImpl();
    private TeacherDAO teacherDao = (TeacherDAO) BeanFactory.getBean("TeacherDAO");
    @Override
    public String addTeacher(Teacher teacher) {
        //1 判断添加用户是否重名
        boolean flag = teacherDao.getName(teacher.getName());
        //2 不存在再添加
        if(flag){
            return "用户名已存在";
        }else{
            boolean add=teacherDao.add(teacher);
            if(add) {
                return "添加用户成功";
            }
        }
        return "添加用户失败";
    }

    @Override
    public List<Teacher> queryAll() {
        //查询所有用户

        return teacherDao.selectALL();
    }

    @Override
    public Teacher queryById(int id) {
        //查询用户信息
        return teacherDao.selectById(id);
    }

    @Override
    public Teacher queryByName(String name) {
        return teacherDao.selectByName(name);
    }

    @Override
    public String deleteTeacher(int id1) {
        //boolean flag = teacherDao.getId(teacher.getId());
        boolean flag=teacherDao.del(id1);
        if(flag) {
            return "删除用户成功";
        }else{
            return "删除用户失败";
        }
    }

    @Override
    public String updateTeacher(Teacher teacher2) {

        boolean flag=teacherDao.upd(teacher2);
        if(flag) {
            return "更新用户成功";
        }else{
            return "更新用户失败";
        }
    }
}

package mysys.dao.impl;

import mysys.dao.TeacherDAO;
import mysys.entity.Teacher;

import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.junit.Assert.*;

public class TeacherDAOImplTest {

    TeacherDAO teacherDAO = new TeacherDAOImpl();
    @org.junit.Test
    public void login() {
    }

    @org.junit.Test
    public void selectALL() {
        List<Teacher> teachers = teacherDAO.selectALL();
        teachers.forEach(System.out::println);
    }

    @org.junit.Test
    public void selectById() {
        Teacher teacher = teacherDAO.selectById(1);
        System.out.println(teacher);
    }

    @org.junit.Test
    public void add() {
        Teacher teacher = new Teacher(0, "test", "test", 0);
        boolean result = teacherDAO.add(teacher);
        System.out.println(result);
    }

    @org.junit.Test
    public void del() {
        boolean del=teacherDAO.del(7);
        assertThat(del,is(true));
    }

    @org.junit.Test
    public void upd() {
        boolean upd=teacherDAO.upd(new Teacher(1,"test1","test1",100));
        assertThat(upd,is(true));
    }
}
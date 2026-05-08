package mysys.view;

import mysys.entity.Student;
import mysys.entity.Teacher;
import mysys.factory.BeanFactory;
import mysys.service.StudentService;
import mysys.service.TeacherService;
import mysys.service.impl.StudentServiceImpl;
import mysys.service.impl.TeacherServiceImpl;
import mysys.util.InputUtil;

import java.sql.SQLOutput;
import java.util.List;

public class TestSys {
    public static InputUtil input = new InputUtil();
    public static void main(String[] args) {
        //InputUtil input = new InputUtil();
        while (true) {
            System.out.println("请选择要操作的对象：\n 1.老师\n 2.学生\n 3.退出系统");
            int choice = InputUtil.inputInt("请选择操作(1-3):");
            switch (choice) {
                case 1:
                    execute_tab_teacher();
                    break;
                case 2:
                    execute_tab_student();
                    break;
                case 3:
                    System.out.println("已退出系统，感谢使用！");
                    return;
                default:
                    System.out.println("输入错误，请重新输入！");
                    break;
            }
        }
    }
    public static void menu_teacher() {
        System.out.println("1.显示老师信息");
        System.out.println("2.根据ID查询老师信息");
        System.out.println("3.根据NAME查询老师信息");
        System.out.println("4.添加老师信息");
        System.out.println("5.删除老师信息");
        System.out.println("6.修改老师信息");
        System.out.println("7.退出系统");
    }

    public static void menu_student() {
        System.out.println("1.显示学生信息");
        System.out.println("2.根据SID查询学生信息");
        System.out.println("3.根据SNAME查询学生信息");
        System.out.println("4.根据GENDER查询学生信息");
        System.out.println("5.添加学生信息");
        System.out.println("6.删除学生信息");
        System.out.println("7.修改学生信息");
        System.out.println("8.退出系统");
    }

    public static void execute_tab_teacher() {
        //TeacherService teacherService=new TeacherServiceImpl();
        TeacherService teacherService= (TeacherService)BeanFactory.getBean("TeacherService");

        while(true){
            menu_teacher();
            int choice= InputUtil.inputInt("请输入操作(1-7):");
            switch (choice) {
                case 1:
                    List<Teacher> teachers=teacherService.queryAll();
                    for(Teacher teacher:teachers) {
                        System.out.println(input.input_teacher(teacher));
                    }
                    //teachers.forEach(System.out::println);
                    break;
                case 2:
                    int id= InputUtil.inputInt("请输入ID：");
                    Teacher teacher=teacherService.queryById(id);
                    if(teacher!=null) {
                        System.out.println(input.input_teacher(teacher));
                    }else {
                        System.out.println("未找到该ID的老师信息！");
                    }
                    break;
                case 3:
                    String name=input.inputString("请输入NAME：");
                    Teacher teacher1=teacherService.queryByName(name);
                    if(teacher1!=null) {
                        System.out.println(input.input_teacher(teacher1));
                    }else {
                        System.out.println("未找到该NAME的老师信息！");
                    }
                    break;
                case 4:
                    String name2=input.inputString("请输入NAME：");
                    String pass=input.inputString("请输入PASS：");
                    double score=input.inputDouble("请输入SCORE：");
                    Teacher teacher3=new Teacher(0,name2,pass,score);
                    String s=teacherService.addTeacher(teacher3);
                    System.out.println(s);
                    break;
                case 5:
                    int id1=input.inputInt("请输入ID：");
                    String s1=teacherService.deleteTeacher(id1);
                    System.out.println(s1);
                    break;
                case 6:
                    int id2=input.inputInt("请输入ID：");
                    Teacher teacher2=teacherService.queryById(id2);
                    if(teacher2!=null) {
                        System.out.println(input.input_teacher(teacher2));
                        String name1=input.inputString("请输入新的NAME：");
                        String pass1=input.inputString("请输入新的PASS：");
                        double score1=input.inputDouble("请输入新的SCORE：");
                        teacher2.setName(name1);
                        teacher2.setPass(pass1);
                        teacher2.setScore(score1);
                        String s2=teacherService.updateTeacher(teacher2);
                        System.out.println(s2);
                    }else {
                        System.out.println("未找到该ID的老师信息！");
                    }
                    break;
                case 7:
                    return;
                default:
                    System.out.println("输入错误，请重新输入！");
                    break;
            }
        }
    }

    public static void execute_tab_student() {
        //StudentService studentService=new StudentServiceImpl();
        StudentService studentService=(StudentService) BeanFactory.getBean("StudentService");

        while(true){
            menu_student();
            int choice= InputUtil.inputInt("请输入操作(1-8):");
            switch (choice) {
                case 1:
                    List<Student> students=studentService.QueryAll();
                    for(Student student:students) {
                        System.out.println(input.input_student(student));
                    }
                    break;
                case 2:
                    int sid= InputUtil.inputInt("请输入SID：");
                    Student student=studentService.QueryBySid(sid);
                    if(student!=null) {
                        System.out.println(input.input_student(student));
                    }else {
                        System.out.println("未找到该SID的学生信息！");
                    }
                    break;
                case 3:
                    String sname=input.inputString("请输入SNAME：");
                    Student student1=studentService.QueryBySname(sname);
                    if(student1!=null) {
                        System.out.println(input.input_student(student1));
                    }else {
                        System.out.println("未找到该SNAME的学生信息！");
                    }
                    break;
                case 4:
                    String gender=input.inputString("请输入GENDER：");
                    List<Student> students1=studentService.QueryAll();
                    for(Student student2:students1) {
                        if(student2.getGender().equals(gender)) {
                            System.out.println(input.input_student(student2));
                        }
                    }
                    break;
                case 5:
                    String sname1=input.inputString("请输入SNAME：");
                    double score=input.inputDouble("请输入SCORE：");
                    String gender1=input.inputString("请输入GENDER：");
                    Student student3=new Student(0,sname1,score,gender1);
                    String s3=studentService.addStudent(student3);
                    System.out.println(s3);
                    break;
                case 6:
                    int sid2=input.inputInt("请输入SID：");
                    String s1=studentService.deleteStudent(sid2);
                    System.out.println(s1);
                    break;
                case 7:
                    int sid3=input.inputInt("请输入SID：");
                    Student student4=studentService.QueryBySid(sid3);
                    if(student4!=null) {
                        System.out.println(input.input_student(student4));
                        String sname2=input.inputString("请输入新的SNAME：");
                        double score2=input.inputDouble("请输入新的SCORE：");
                        String gender2=input.inputString("请输入新的GENDER：");
                        student4.setSname(sname2);
                        student4.setScore(score2);
                        student4.setGender(gender2);
                        String s4=studentService.updateStudent(student4);
                        System.out.println(s4);
                    }else {
                        System.out.println("未找到该SID的学生信息！");
                    }
                    break;
                case 8:
                    return;
                default:
                    System.out.println("输入错误，请重新输入！");
                    break;
            }
        }
    }
}

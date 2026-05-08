package mysys.util;

import mysys.entity.Student;
import mysys.entity.Teacher;

import java.util.Scanner;

public class InputUtil {
    static Scanner scanner = new Scanner(System.in);

    public static int inputInt(String Msg) {
        System.out.print(Msg);
        return scanner.nextInt();
    }

    public static String inputString(String Msg) {
        System.out.print(Msg);
        return scanner.next();
    }

    public static double inputDouble(String Msg) {
        System.out.print(Msg);
        return scanner.nextDouble();
    }

    public static String input_teacher(Teacher Teacher) {
        //int id=null;
        int id=Teacher.getId();
        String name=Teacher.getName();
        String pass=Teacher.getPass();
        double score=Teacher.getScore();
        return"Id:"+id+" 姓名:"+name+" 密码:"+pass+" 积分:"+score;
    }

    public static String input_student(Student Student) {
        int sid=Student.getSid();
        String sname=Student.getSname();
        double score=Student.getScore();
        String gender=Student.getGender();
        return"学号:"+sid+" 姓名:"+sname+" 成绩:"+score+" 性别:"+gender;
    }
}

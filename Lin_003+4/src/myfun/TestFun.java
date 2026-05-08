package myfun;

import java.sql.SQLOutput;
import java.sql.DriverManager;

public class TestFun {
    public static void main(String[] args) {
        My<Integer> my1=new My<Integer>(19);
        showFun(my1);
        My<Double> my2=new My<Double>(23.5);
        showFun(my2);
//        My<String> my3=new My<String>("Hello");
//        showFun2(my3);

        My<Number> my4=new My<Number>(3.14);
        showFun2(my4);

        My<Object> my5=new My<Object>("Hello");
        showFun2(my5);
    }

    //上限 限制泛型类型
    public static void showFun(My<? extends Number> my){
        System.out.println(my);
    }

    //下限 限制泛型类型
    public static void showFun2(My<? super Number> my){
        System.out.println(my);
    }
}

class My<T>{
    private T t;
    public My(T t){
        this.t = t;
    }

    public T getT() {
        return t;
    }

    @Override
    public String toString() {
        return "My{" +
                "t=" + t +
                '}';
    }

    public void setT(T t) {
        this.t = t;
    }
}

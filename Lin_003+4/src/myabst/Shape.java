package myabst;

public abstract class Shape {
    public void print(String title,double result){
        System.out.println(title+":"+result);
    }
    //图形名称
    public abstract String  getName();
    //周长
    public abstract double getGirth();
    //面积
    public abstract double getArea();
}

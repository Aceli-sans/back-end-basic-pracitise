package myinterface;

public class TestFly {
    public static void main(String[] args) {
        System.out.println(Fly.dis);

        //匿名内部类
        new Fly() {
            @Override
            public void fly() {
                System.out.println("fly");
            }
        }.fly();
    }
}

class Bird implements Fly {
    @Override
    public void fly() {
        System.out.println("Bird fly");
    }
}

interface A{
    void showA();
}
interface B {
    void showB();
}
interface C extends A, B {
    void showC();
}
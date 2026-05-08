package myabst;

public class TestShape {
    public static void main(String[] args) {
        //多态
        Shape shape[] = new Shape[2];
        shape[0] = new Circle(5.0);
        shape[1] = new Rect(4.0, 6.0);
        for(int i=1;i<=shape.length;i++){
            shape[i].print(shape[i].getName()+"'s Girth",shape[i].getGirth());
            shape[i].print(shape[i].getName()+"'s Area",shape[i].getArea());
        }
    }
}

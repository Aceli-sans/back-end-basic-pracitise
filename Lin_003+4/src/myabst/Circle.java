package myabst;

public class Circle extends Shape {
    private double r;

    public Circle(double r) {
        this.r = r;
    }

    @Override
    public String getName() {
        return "Circle";
    }

    @Override
    public double getGirth() {
        return 2 * r * Math.PI;
    }

    @Override
    public double getArea() {
        return Math.PI * this.r * this.r;
    }
}

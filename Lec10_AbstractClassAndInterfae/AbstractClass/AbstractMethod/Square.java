package Lec10_AbstractClassAndInterfae.AbstractClass.AbstractMethod;

public class Square extends Shape {

    private double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double CalculateArea() {
        return side * side;
    }
}

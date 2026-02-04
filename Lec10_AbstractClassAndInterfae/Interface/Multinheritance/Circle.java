package Lec10_AbstractClassAndInterfae.Interface.Multinheritance;

public class Circle implements IShape, IColor {

    @Override
    public void drawShape() {
        System.out.println("Drawing a circle");
    }

    @Override
    public void fillColor() {
        System.out.println("fliing the circle with green");
    }
}

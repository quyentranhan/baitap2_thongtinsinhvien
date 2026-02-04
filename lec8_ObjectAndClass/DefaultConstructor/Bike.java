package lec8_ObjectAndClass.DefaultConstructor;

public class Bike {

    Bike() {
        System.out.println("Bike is created");
    }

    public static void main(String[] args) {
        Bike bike = new Bike();
    }
}

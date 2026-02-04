package lec8_ObjectAndClass.OverLoading;

public class Promotion {

    public void display(int a) {
        System.out.println("Int: " + a);
    }

    public void display(double a) {
        System.out.println("Double: " + a);
    }

    public static void main(String[] args) {
        Promotion object = new Promotion();
        object.display(5);
        object.display(5.0);
        object.display(5L);
    }
}

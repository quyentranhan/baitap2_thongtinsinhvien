package Lec11_Encapsulation.AccessModifier.Rule1;

public class AccessModifier {

    private int pvt = 1;
    int defaults = 2;
    protected int pro = 3;
    public int pbl = 4;

    public void display() {
        System.out.println(pvt);
        System.out.println(defaults);
        System.out.println(pro);
        System.out.println(pbl);
    }

    public static void main(String[] args) {
        AccessModifier object = new AccessModifier();
        object.display();
    }
}

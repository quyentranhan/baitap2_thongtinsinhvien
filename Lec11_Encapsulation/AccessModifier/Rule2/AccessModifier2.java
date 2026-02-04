package Lec11_Encapsulation.AccessModifier.Rule2;

public class AccessModifier2 extends AccessModifier {

    @Override
    public void display() {
        System.out.println(getPvt());
        System.out.println(df);
        System.out.println(pro);
        System.out.println(pbl);
    }
}

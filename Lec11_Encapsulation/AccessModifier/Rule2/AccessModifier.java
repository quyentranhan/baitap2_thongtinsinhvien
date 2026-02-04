package Lec11_Encapsulation.AccessModifier.Rule2;

public class AccessModifier {

    private int pvt = 1;

    public int getPvt() {
        return pvt;
    }
    int df = 2;
    protected int pro = 3;
    public int pbl = 4;

    public void display() {
        System.out.println(pvt);
        System.out.println(df);
        System.out.println(pro);
        System.out.println(pbl);
    }
}

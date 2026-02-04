package Lec11_Encapsulation.AccessModifier.test2.Rule4andRule5;

import Lec11_Encapsulation.AccessModifier.Rule4.AccessModifier;

public class AccessModifierSubClass extends AccessModifier {

    @Override
    public void display() {
        System.out.println(getPvt());
        System.out.println(getDf());
        System.out.println(pro);
        System.out.println(pbl);
    }

    public static void main(String[] args) {
        AccessModifier object = new AccessModifier();
        object.display();
    }
}

package Lec11_Encapsulation.AccessModifier.test2.Rule4andRule5;

import Lec11_Encapsulation.AccessModifier.Rule5.AccessModifier;

public class AccessModifierNonSubClass {

    public static void main(String[] args) {
        AccessModifier object = new AccessModifier();
        System.out.println(object.getPvt());
        System.out.println(object.getDf());
        System.out.println(object.getPro());
        System.out.println(object.pbl);
    }
}

package Lec11_Encapsulation.AccessModifier.FinalKeyWord;

public class FinalVariable {

    int speedlimit = 90;

    void run() {
        speedlimit = 400;
    }

    public static void main(String[] args) {
        FinalVariable obj = new FinalVariable();
        obj.run();
        System.out.println(obj.speedlimit);
    }
}

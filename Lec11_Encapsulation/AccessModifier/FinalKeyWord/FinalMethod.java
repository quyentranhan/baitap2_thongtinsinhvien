package Lec11_Encapsulation.AccessModifier.FinalKeyWord;

public class FinalMethod {
    void run(){
        System.out.println("running");
    }
}
class Honda extends FinalMethod{
    @Override
    void run(){
        System.out.println("running safely with 100kmph");
    }
    public static void main(String[] args) {
        Honda honda = new Honda();
        honda.run();
    }
}
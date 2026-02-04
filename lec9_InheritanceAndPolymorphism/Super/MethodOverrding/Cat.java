package lec9_InheritanceAndPolymorphism.Super.MethodOverrding;

public class Cat extends Animal {

    @Override
    void makeSound() {
        super.makeSound();
        System.out.println("Meows Meows");
    }
}

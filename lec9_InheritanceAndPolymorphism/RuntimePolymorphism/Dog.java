package lec9_InheritanceAndPolymorphism.RuntimePolymorphism;

public class Dog extends Animal {

    @Override
    void makeSound() {
        System.out.println("Barks barks");
    }
}

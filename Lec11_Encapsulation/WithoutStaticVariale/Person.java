package Lec11_Encapsulation.WithoutStaticVariale;

public class Person {

    private String name;
    private int count = 0;

    public Person(String n) {
        name = n;
        count++;
        System.out.println(count);
    }

    public static void main(String[] args) {
        Person s1 = new Person("Trang");
        Person s2 = new Person("Duong");
        Person s3 = new Person("Huyen");

    }
}

import java.util.Random;
import java.util.Scanner;
public class Method {
    public static void main(String[] args) {
        Person p1 = new Person();
        p1.name = "Макс";
        p1.age = 17;
        p1.tall = 167;
        p1.sayHello();
        Person p2 = new Person();
        p2.name = "Настя";
        p2.age = 14;
        p2.tall = 123;
        p2.sayHello();
    }
}
class Person{
    String name;
    int age;
    int tall;
    void sayHello(){
        System.out.println("Привіт! Моє імя "+ name +"\nМені " + age + " років\n" + "Мій зріст " + tall + " см\n");
    }
}
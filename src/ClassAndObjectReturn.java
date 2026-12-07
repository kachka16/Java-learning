import java.util.Random;
import java.util.Scanner;
public class ClassAndObjectReturn {
    public static void main(String[] args) {
        Persons p1 = new Persons();
        p1.name = "Макс";
        p1.age = 17;
        int age = p1.calculateYearsToRetirement();
        System.out.print("Залишилося " + age + " років до пенсії");
    }
}
class Persons{
    String name;
    int age;
    int calculateYearsToRetirement(){
        int years = 65- age;
        return years;
    }
}
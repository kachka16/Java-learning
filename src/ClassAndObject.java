import java.util.Random;
import java.util.Scanner;
public class ClassAndObject {
    public static void main(String[] args) {
        Car car1 = new Car();
        car1.brand = "Ford";
        car1.year = 1984;
        car1.mileage = 170000;

        Car car2 = new Car();
        car2.brand = "Tesla";
        car2.year = 2002;
        car2.mileage = 180000;

        System.out.print("_Машина №1_\nБренд: " + car1.brand + "\nРік: " + car1.year + "\nПробіг: " + car1.mileage + "\n\n_Машина №2_\nБренд: " + car2.brand + "\nРік: " + car2.year + "\nПробіг: " + car2.mileage);
    }
}
class Car{
    String brand;
    int year;
    int mileage;
}

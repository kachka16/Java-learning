import java.util.Scanner;

public class InputScanner {
    public static void main(String[] arg){
        Scanner scan = new Scanner(System.in);
        System.out.print("Введіть своє ім'я: ");
        String name = scan.nextLine();
        System.out.print("Введіть рік народження ");
        int year = scan.nextInt();
        System.out.print("Ваше ім'я " + name + "\nВаш вік: " + (2026-year));


        System.out.print("Введіть перше дробове число: ");
        double d1 = scan.nextDouble();
        System.out.print("Введіть друге дробове число: ");
        double d2 = scan.nextDouble();
        System.out.print("Введіть третє дробове число: ");
        double d3 = scan.nextDouble();
        System.out.print("Середнє арифметичне: "+ ((d1+d2+d3)/3));


    }
}

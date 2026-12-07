import java.util.Scanner;

public class WhileDo {
    public static void main(String[] arg){
        Scanner scan = new Scanner(System.in);
        int number;
        System.out.println("Введіть пароль 1234");
        do{
            number = scan.nextInt();
            System.out.println("Ви ввели: " + number);

        }while(number!= 1234);
        System.out.println("Ви ввели 1234! \n");

        System.out.println("Введіть додатнє число ");
        int number2;
        do{
            number2 = scan.nextInt();
            System.out.println("Ви ввели: " + number2);
        }while (number2<=0);
        System.out.print("Ви ввели додатнє число! ");
    }
}

import java.util.Scanner;

public class BreakAndContinue {
    public static void main(String[] arg){

        Scanner scan = new Scanner(System.in);
        int number;
        int sum = 0;
        System.out.println("Введіть тільки додатні числа!");
        while(true){
            number = scan.nextInt();
            if(number<0){
                break;
            }
            sum+=number;
            System.out.println("Сума: " + sum);
        }
        System.out.println("Ви ввели від'ємне число!\n");

        System.out.println("Числа які не діляться на 3: ");
        for(int i = 1; i<=30; i++){
            if(i%3==0){
                continue;
            }
            System.out.println(i);
        }
    }
}

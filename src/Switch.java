import java.util.Scanner;

public class Switch {
    public static void main(String[] arg){
        Scanner scan = new Scanner(System.in);
        System.out.print("Введіть назву дня тижня ");
        String day = scan.nextLine();
        switch (day){
            case "понеділок":
                System.out.println("Робочий день");
                break;
            case "вівторок":
                System.out.println("Робочий день");
                break;
            case "середа":
                System.out.println("Робочий день");
                break;
            case "четвер":
                System.out.println("Робочий день");
                break;
            case "п'ятниця":
                System.out.println("Робочий день");
                break;
            case "субота":
                System.out.println("Вихідний день");
                break;
            case "неділя":
                System.out.println("Вихідний день");
                break;
            default:
                System.out.println("Невірно!");
        }

        System.out.print("Введіть номер місяця ");
        int mounth = scan.nextInt();
        switch (mounth){
            case 1:
                System.out.print("Січень");
                break;
            case 2:
                System.out.print("Лютий");
                break;
            case 3:
                System.out.print("Березень");
                break;
            case 4:
                System.out.print("Квітень");
                break;
            case 5:
                System.out.print("Травень");
                break;
            case 6:
                System.out.print("Червень");
                break;
            case 7:
                System.out.print("Липень");
                break;
            case 8:
                System.out.print("Серпень");
                break;
            case 9:
                System.out.print("Вересень");
                break;
            case 10:
                System.out.print("Жовтень");
                break;
            case 11:
                System.out.print("Листопад");
                break;
            case 12:
                System.out.print("Грудень");
                break;
            default:
                System.out.print("Невірно!");
        }
    }
}

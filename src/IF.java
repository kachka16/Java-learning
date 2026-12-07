public class IF {
    public static void main(String[] arg){
        int s = 29;
        if(s>=90){
            System.out.println("Неймовірно");
        }
        else if(s>=75){
            System.out.println("Добре");
        }
        else if(s>=50){
            System.out.println("Не погано");
        }
        else if(s>=0){
            System.out.println("Погано");
        }
        else if(s< 0 || s>100){
            System.out.println("Невірний бал");
        }

        int number = -57;
        if(number%2==0 && number>=0){
            System.out.print("Число парне та додатнє");
        }
        else{
            System.out.print("Число не підходить");
        }
    }
}

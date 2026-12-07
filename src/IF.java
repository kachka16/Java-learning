public class IF {
    public static void main(String[] arg){
        int s = 29;
        if(s>=90){
            System.out.print("Неймовірно");
        }
        else if(s>=75){
            System.out.print("Добре");
        }
        else if(s>=50){
            System.out.print("Не погано");
        }
        else if(s>=0){
            System.out.print("Погано");
        }
        else if(s< 0 || s>100){
            System.out.print("Невірний бал");
        }
    }
}

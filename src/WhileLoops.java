public class WhileLoops {
    public static void main(String[] arg){
        int number = 10;
        while(number>0){
            System.out.println(number);
            number-=1;
        }
        System.out.println("Старт!\n");

        int number2 = 1;
        int sum= 0;
        while(number2<=100){
            sum+=number2;
            number2++;
        }
        System.out.println("Сума чисел: " + sum);
    }
}

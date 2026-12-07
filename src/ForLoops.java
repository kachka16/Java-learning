public class ForLoops {
    public static void main(String[] arg){
        System.out.println("Числа кратні 5: ");
        for(int i = 0; i<=50; i+=5){
            System.out.println(i);
        }
        int f = 1;
        for(int i = 1; i<=7; i++){
            f*=i;
        }
        System.out.println("Факторіал числа 7: " + f);
    }
}

import java.util.Scanner;
public class Arrays {
    public static void main(String[] args) {
        int[] n = new int[10];
        int k =0;
        for(int i =0; i<10;i++){
            n[i]= i*k;
            k++;
        }
        for(int i =0; i<10;i++){
            System.out.println(n[i]);
        }
    }
}

import java.util.Random;
import java.util.Scanner;
public class Matrix {
    public static void main(String[] args) {
        int[][] m = new int[4][4];
        Random random = new Random();
        for(int i =0; i<m.length; i++){
            for(int j =0; j<m[i].length; j++){
                m[i][j] = random.nextInt(10);
            }
        }
        for(int i =0; i<m.length; i++){
            for(int j =0; j<m[i].length; j++){
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }
}


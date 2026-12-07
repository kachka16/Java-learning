import java.util.Scanner;
    public class ForEach {
        public static void main(String[] args) {
            String[] str = new String[5];
            str[0] = "Полтава";
            str[1] = "Харьків";
            str[2] = "Київ";
            str[3] = "Дніпро";
            str[4] = "Вінниця";
            int n = 0;
            for(String s : str){
                if(str[n].length() > 6){
                    System.out.println(str[n]);
                }
                n++;
            }
        }
    }

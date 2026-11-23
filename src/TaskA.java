import java.util.Scanner;
public class TaskA {
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        String t=in.nextLine();
        for(int i=0;i<t.length();i++){
            char c=t.charAt(i);
            System.out.print(Character.toUpperCase(c));
        }
    }
}
import java.util.Scanner;
public class TaskF {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        String s=in.nextLine();

        for (char b : s.toCharArray()) {
            if (Character.isLetter(b)){
                System.out.print(b);
            }
        }
    }
}

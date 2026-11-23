import java.util.Scanner;
public class TaskG {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        String str1 =in.nextLine();
        String[] words = str1.split(" +");

        String newtext = String.join("_", words);
        System.out.println(newtext);
    }
}

import java.util.Scanner;
public class TaskJ {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        String str1 =in.nextLine();
        String[] words = str1.split(" +");
        String l="";
        for(int i=0;i<words.length;i++){
            if(words[i].length()>l.length()){
                l=words[i];
            }
        }
        System.out.print(l);
    }
}
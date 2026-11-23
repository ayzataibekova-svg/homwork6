import java.util.Scanner;
public class TaskI {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        String t= in.nextLine();
        String s="";
        for(int i=t.length()-1;i>=0;i--) {
            s+=t.charAt(i);
        }
        if(t.equals(s)){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not Palindrome");
        }
    }
}

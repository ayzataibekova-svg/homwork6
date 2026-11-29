import java.util.Scanner;
public class TaskK{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        int a=in.nextInt();
        String s=in.next();
        int b=in.nextInt();

        for(int i=0;i<s.length();i++) {
            char c = s.charAt(i);
            if (s.equals("+")) {
                System.out.println(a + b);
            } else if (s.equals("-")) {
                System.out.println(a - b);
            } else if (s.equals("*")) {
                System.out.println(a * b);
            } else if (s.equals("/")) {
                System.out.println(a / b);
            }
        }
    }
}
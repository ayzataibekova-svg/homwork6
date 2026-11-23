import java.util.Scanner;
public class TaskC {
    public static boolean isLower(char c) {
        c = Character.toLowerCase(c);
        if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
            return true;
        return false;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String t = in.nextLine();
        int c = 0;
        for (int i = 0; i < t.length(); i++) {
            char ca = t.charAt(i);
            if (Character.isLetter(ca) && !isLower(ca)) {
                c++;
            }
        }
        System.out.print(c);
    }
}
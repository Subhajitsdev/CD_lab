import java.util.*;

public class PatternChecker {    
    public static boolean isA(String str) {
        return str.equals("a");     }
    public static boolean isABB(String str) {
        // Pattern: zero or more 'a' followed by one or more 'b'
        return str.matches("abb");    }
    public static boolean isAStarBPlus(String str) {
        int i=0; int n = str.length();
        while(i<n && str.charAt(i)=='a') i++;
        int bCount = 0;
        while(i<n && str.charAt(i)=='b'){ i++;  bCount++;}
        if(i==n && bCount>0) return true;
        else{return false;}
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String pattern = sc.nextLine();
        if (isA(pattern)) {
            System.out.println("The string belongs to expression: 'a'");
        }
        else if (isAStarBPlus(pattern)) {
            System.out.println("The string belongs to expression: 'a*b+'");
        }
        else if (isABB(pattern)) {
            System.out.println("The string belongs to expression: 'abb'");
        }
        else {
            System.out.println("The string is not recognized");
        }
        sc.close();
    } }

import java.util.*;

public class CommentChecker {
    static int count;
    
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a line of code:");
        String line = sc.nextLine().trim();
        checkComment(line);
        sc.close();
        
    }
    public static void checkComment(String line) {

        if (line.startsWith("//")) {
            System.out.println("This is a single-line comment.");
        }
    
        else if (line.startsWith("/*") && line.endsWith("*/")) {
            System.out.println("This is a complete multi-line comment.");
        }
        else if (line.startsWith("/*")) {
            count = 1;
            System.out.println("This is the start of a multi-line comment block.");
        }
        else if (line.endsWith("*/")) {
            if(count == 1)
            {   System.out.println("End of a multi-line comment block.");
                count = 0;
            } 
        }else {
            if(count == 1)
      {   System.out.println("Part of a multi-line comment block.");
                
            }else 
                System.out.println("Not a comment.");
        }
    }
}

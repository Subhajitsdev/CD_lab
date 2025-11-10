import java.util.*;
public class BreakChecker {
    public static void main(String[] args) {
        String code = """
            int a = 0;
            if(a > 2){
                break;   // INVALID
            }
            for(int i = 0; i < 5; i++){
                if(i == 3){
                    break;   // VALID
                }
            }
            while(a < 3){
                {
                    a++;
                    break;   // VALID
                }
            }
            """;       
       // String pattern = "(?=[^a-zA-Z0-9_])|(?<=[^a-zA-Z0-9_])";
       //String tokens[] = code.split(pattern);
        String[] tokens = code.replace("{", " { ")
                              .replace("}", " } ")
                              .replace(";", " ; ")
                              .replace("(", " ( ")
                              .replace(")", " )" )                            
                                .split("\\s+");
        System.out.println("Tokens: " + Arrays.toString(tokens));
        Stack<String> stack = new Stack<>(); 
        int loopDepth = 0;
        boolean loopPending = false;
        for(String tok : tokens) {
            if(tok.isEmpty()) continue;

            // Loop keyword encountered (but block not started yet)
            if (tok.startsWith("for") || tok.startsWith("while") || tok.equals("do")) {
                 loopPending = true;
            }            
// Open brace
            else if(tok.equals("{")) {
                System.out.println("Encountered opening brace.");
                if(loopPending) {
                    stack.push("LOOP");   // loop block starts
                    loopDepth++;
                    System.out.println("Entered a loop block. Current loop depth: " + loopDepth);
                    loopPending = false;
                }
                stack.push("{");  // push every opening brace
            }
            // Close brace
            else if(tok.equals("}")) {
                System.out.println("Encountered closing brace.");
                if(!stack.isEmpty()) {
                    stack.pop(); 
                }
                // check if loop brace close
                if(!stack.isEmpty() && stack.peek().equals("LOOP")) {
                    stack.pop(); // remove LOOP
                    loopDepth--;
                    System.out.println("Exited a loop block. Current loop depth: " + loopDepth);
                }
            }
            // btreakcase
            else if(tok.equals("break")) {
                if(loopDepth > 0) {
                    System.out.println("Valid break.");
                } else {
                    System.out.println("INVALID break found outside loop!");
                }
            }
        }
    }
}
